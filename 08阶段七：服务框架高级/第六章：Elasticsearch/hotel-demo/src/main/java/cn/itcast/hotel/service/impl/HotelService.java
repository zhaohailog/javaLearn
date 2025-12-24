package cn.itcast.hotel.service.impl;

import cn.itcast.hotel.mapper.HotelMapper;
import cn.itcast.hotel.pojo.Hotel;
import cn.itcast.hotel.pojo.HotelDoc;
import cn.itcast.hotel.pojo.RequestParams;
import cn.itcast.hotel.pojo.RequestResult;
import cn.itcast.hotel.service.IHotelService;
import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.elasticsearch.action.delete.DeleteRequest;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.common.geo.GeoPoint;
import org.elasticsearch.common.unit.DistanceUnit;
import org.elasticsearch.common.xcontent.XContentType;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.index.query.functionscore.FunctionScoreQueryBuilder;
import org.elasticsearch.index.query.functionscore.ScoreFunctionBuilder;
import org.elasticsearch.index.query.functionscore.ScoreFunctionBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.aggregations.Aggregation;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.sort.SortBuilders;
import org.elasticsearch.search.sort.SortOrder;
import org.elasticsearch.search.suggest.Suggest;
import org.elasticsearch.search.suggest.SuggestBuilder;
import org.elasticsearch.search.suggest.SuggestBuilders;
import org.elasticsearch.search.suggest.completion.CompletionSuggestion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class HotelService extends ServiceImpl<HotelMapper, Hotel> implements IHotelService {

    @Autowired
    private RestHighLevelClient client;
    @Autowired
    private RestHighLevelClient restHighLevelClient;


    // 请求列表
    @Override
    public RequestResult getList(RequestParams params) {

        int page = params.getPage();
        int size = params.getSize();
        SearchRequest searchRequest = new SearchRequest("hotel");
        handleBoolQuery(searchRequest, params);
        // 分页逻辑
        searchRequest.source().from((page - 1) * size).size(size); // 分页

        // 排序，地理位置
        String location = params.getLocation();
        if (location != null && !"".equals(location)) {
            searchRequest.source().sort(
                    SortBuilders
                            .geoDistanceSort("location",new GeoPoint(location))// 距离字段，纬度，经度
                            .order(SortOrder.ASC) // 升序降序，升序
                            .unit(DistanceUnit.KILOMETERS) // 单位
            );
        }

       try {
           SearchResponse searchResponse = client.search(searchRequest, RequestOptions.DEFAULT);
           SearchHits hits = searchResponse.getHits();
           long total = hits.getTotalHits().value;// 总条数
           SearchHit[] hits1 = hits.getHits();
           ArrayList<HotelDoc> hotelDocs = new ArrayList<>();
           for (SearchHit hit : hits1) {
               String sourceAsString = hit.getSourceAsString();
               // fastjson将json字符串转换成实体类
               HotelDoc hotelDoc = JSON.parseObject(sourceAsString, HotelDoc.class);
               // 解析地理排序的位置
               Object[] sortValues = hit.getSortValues();
               if (sortValues != null && sortValues.length > 0) {
                   Object distance = sortValues[0];
                   hotelDoc.setDistance(distance); // 实体类设置距离
               }
               hotelDocs.add(hotelDoc);
           }
           RequestResult requestResult = new RequestResult(total, hotelDocs);
           return requestResult;

       } catch (IOException e) {
           throw new RuntimeException(e);
       }
    }

    @Override
    public Map<String, List<String>> filters(RequestParams params) {
        Map<String, List<String>> stringListMap = new HashMap<>();
        SearchRequest searchRequest = new SearchRequest("hotel");
        handleBoolQuery(searchRequest, params); // query
        searchRequest.source().size(0);
        // aggregation
        List<String> cityList = getMapValueWithKey(searchRequest, "city");// 城市的
        List<String> brandList = getMapValueWithKey(searchRequest, "brand"); // 品牌
        List<String> starList = getMapValueWithKey(searchRequest, "starName"); // 星级
        stringListMap.put("城市", cityList);
        stringListMap.put("品牌", brandList);
        stringListMap.put("星级", starList);
        return stringListMap;

    }

    // 数据补全
    @Override
    public List<String> getSuggestion(String prefix) {

        try {
            SearchRequest request = new SearchRequest("hotel");
            request.source().suggest(
                    new SuggestBuilder().addSuggestion(
                            "suggestions",
                            SuggestBuilders.completionSuggestion("suggestion")
                                    .prefix(prefix)
                                    .size(100)
                    )
            );
            SearchResponse response = client.search(request, RequestOptions.DEFAULT);

            Suggest suggest = response.getSuggest();
            CompletionSuggestion suggestions = suggest.getSuggestion("suggestions");
            List<CompletionSuggestion.Entry.Option> options = suggestions.getOptions();
            ArrayList<String> suggestionss = new ArrayList<>();
            for (CompletionSuggestion.Entry.Option option : options) {
                CompletionSuggestion.Entry.Option option1 = option;
                String string = option1.getText().toString();
                suggestionss.add(string);
            }
            return suggestionss;
        }catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // 修改或者增加索引库文档
    @Override
    public void insertOrUpdate(String message) {
       try{
           // 根据mq监听的id,查询Mysql获取到对应行数据
           Hotel hotel = this.getById(Long.parseLong(message));
           HotelDoc hotelDoc = new HotelDoc(hotel);
           // 创建request
           IndexRequest indexRequest = new IndexRequest("hotel").id(hotelDoc.getId().toString());
           // dsl
           indexRequest.source(JSON.toJSONString(hotelDoc), XContentType.JSON);
           // 发送请求
           client.index(indexRequest,RequestOptions.DEFAULT);
       } catch (IOException e) {
           throw new RuntimeException(e);
       }
    }

    // 根据Id删除索引库的某个文档
    @Override
    public void delete(String message) {

       try{
           DeleteRequest deleteRequest = new DeleteRequest("hotel", message);
           client.delete(deleteRequest,RequestOptions.DEFAULT);
       }catch (IOException e) {
           throw new RuntimeException(e);
       }

    }

    private List<String> getMapValueWithKey(SearchRequest searchRequest,String key) {
        try {
        searchRequest.source().aggregation(
                AggregationBuilders
                        .terms(key)
                        .field(key)
                        .size(100)
        );
        SearchResponse  response = restHighLevelClient.search(searchRequest, RequestOptions.DEFAULT);
        Terms cityAgg = response.getAggregations().get(key);
        ArrayList<String> list = new ArrayList<>();
        cityAgg.getBuckets().forEach(b -> {
            String value = b.getKeyAsString();
            list.add(value);
        });

        return list;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // function score query 查询
    private void handleBoolQuery(SearchRequest searchRequest,RequestParams params) {

        String key = params.getKey();
        // 组合过滤，用Boolean过滤
        BoolQueryBuilder queryBuilder = QueryBuilders.boolQuery();
        // Bool,全文检索查询
        // 健壮性判断
        if (key == null || "".equals(key)) {
            // 参数为空，就查全部
            queryBuilder.must(QueryBuilders.matchAllQuery());
        }else {
            // copy字段有问题，先全文检索name字段
            queryBuilder.must(QueryBuilders.matchQuery("name", key)); // 全文检索
        }
        // 城市
        if (params.getCity() != null && !"".equals(params.getCity())) {
            // 精确查询
            queryBuilder.filter(QueryBuilders.termQuery("city", params.getCity()));

        }
        // 品牌
        if (params.getBrand() != null && !"".equals(params.getBrand())) {
            // 精确查询
            queryBuilder.filter(QueryBuilders.termQuery("brand", params.getBrand()));

        }
        // 星级
        if (params.getStarName() != null && !"".equals(params.getStarName())) {
            // 精确查询
            queryBuilder.filter(QueryBuilders.termQuery("starName", params.getStarName()));

        }
        // 价格
        if (params.getMinPrice()  != null && params.getMaxPrice()  != null) {
            // 范围查询
            queryBuilder.filter(QueryBuilders.rangeQuery("price").gte(params.getMinPrice()).lte(params.getMaxPrice()));
        }

        // function score query
        FunctionScoreQueryBuilder functionScoreQueryBuilder = QueryBuilders.functionScoreQuery(
                queryBuilder,
                new FunctionScoreQueryBuilder.FilterFunctionBuilder[]{
                        new FunctionScoreQueryBuilder.FilterFunctionBuilder(
                                QueryBuilders.termQuery("isAd",true),
                                ScoreFunctionBuilders.weightFactorFunction(10)
                        )
                }
        );
        searchRequest.source().query(functionScoreQueryBuilder);
    }

















}


