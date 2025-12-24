package cn.itcast.hotel;

import cn.itcast.hotel.pojo.Hotel;
import cn.itcast.hotel.pojo.HotelDoc;
import cn.itcast.hotel.service.IHotelService;
import com.alibaba.fastjson.JSON;
import org.apache.http.HttpHost;
import org.elasticsearch.action.admin.indices.delete.DeleteIndexRequest;
import org.elasticsearch.action.bulk.BulkRequest;
import org.elasticsearch.action.delete.DeleteRequest;
import org.elasticsearch.action.get.GetRequest;
import org.elasticsearch.action.get.GetResponse;
import org.elasticsearch.action.index.IndexRequest;
import org.elasticsearch.action.search.SearchRequest;
import org.elasticsearch.action.search.SearchResponse;
import org.elasticsearch.action.update.UpdateRequest;
import org.elasticsearch.client.RequestOptions;
import org.elasticsearch.client.RestClient;
import org.elasticsearch.client.RestHighLevelClient;
import org.elasticsearch.client.indices.CreateIndexRequest;
import org.elasticsearch.client.indices.GetIndexRequest;
import org.elasticsearch.common.xcontent.XContentType;
import org.elasticsearch.index.query.BoolQueryBuilder;
import org.elasticsearch.index.query.QueryBuilders;
import org.elasticsearch.search.SearchHit;
import org.elasticsearch.search.SearchHits;
import org.elasticsearch.search.aggregations.Aggregation;
import org.elasticsearch.search.aggregations.AggregationBuilders;
import org.elasticsearch.search.aggregations.Aggregations;
import org.elasticsearch.search.aggregations.bucket.terms.Terms;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightBuilder;
import org.elasticsearch.search.fetch.subphase.highlight.HighlightField;
import org.elasticsearch.search.sort.SortOrder;
import org.elasticsearch.search.suggest.Suggest;
import org.elasticsearch.search.suggest.SuggestBuilder;
import org.elasticsearch.search.suggest.SuggestBuilders;
import org.elasticsearch.search.suggest.completion.CompletionSuggestion;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.util.CollectionUtils;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import static cn.itcast.hotel.HotelConsts.MAPPING_TEMPLATE;

@SpringBootTest
class HotelDemoApplicationTests {

    // es client
    private RestHighLevelClient restHighLevelClient;

    // service
    @Autowired
    private IHotelService hotelService;

    @BeforeEach
    void setUp() {
        this.restHighLevelClient = new RestHighLevelClient(RestClient.builder(HttpHost.create("http://47.105.104.196:9200")));
    }

//    @Test
//    void testInit(){
//        System.out.println("啊哈哈：" + restHighLevelClient);
//    }
//
//    // 创建索引库
//    @Test
//    void testCreateIndex() throws IOException {
//        // 1.创建索引库的请求（指定索引库名称）
//        CreateIndexRequest request = new CreateIndexRequest("hotel");
//        // 2.指定DSL字符串，类型
//        request.source(MAPPING_TEMPLATE, XContentType.JSON);
//        // 3.创建request
//        restHighLevelClient.indices().create(request, RequestOptions.DEFAULT);
//    }
//
//
//    // 删除索引库
//    @Test
//    void testDeleteIndex() throws IOException {
//        DeleteIndexRequest request = new DeleteIndexRequest("hotel");
//        restHighLevelClient.indices().delete(request, RequestOptions.DEFAULT);
//    }
//
//
//    // 判断索引库是否存在
//    @Test
//    void testExistStatusOfIndex() throws IOException {
//        GetIndexRequest request = new GetIndexRequest("hotel");
//        boolean exists = restHighLevelClient.indices().exists(request, RequestOptions.DEFAULT);
//        System.err.println(exists ? "hotel索引库存在！" : "hotel索引库不存在！");
//    }
//
//    @AfterEach
//    void tearDown() throws IOException {
//        this.restHighLevelClient.close();
//    }
//
//    @Test
//    void contextLoads() {
//    }
//
//
//    /// /////////////////////////////// ----  索引库文档操作 -------------------------
//
//
//    // 索引库添加文档
//    @Test
//    void testAddDoc() throws IOException {
//        // 先从Mysql数据库根据id查询对应的数据
//        Hotel hotel = hotelService.getById(36934L);
//        // 将mysql实体类转换索引库的实体类
//        HotelDoc hotelDoc = new HotelDoc(hotel);
//        // 创建文档请求对象（索引库名称，指定的文档id）
//        IndexRequest indexRequest = new IndexRequest("hotel").id(hotelDoc.getId().toString());
//        // DSL，通过fasterjson来处理数据
//        indexRequest.source(JSON.toJSONString(hotelDoc),XContentType.JSON);
//        // 发送请求
//        restHighLevelClient.index(indexRequest, RequestOptions.DEFAULT);
//    }
//
//
//
//    // 索引库根据id查询文档
//    @Test
//    void testGetDocById() throws IOException {
//        // 创建文档查询请求
//        GetRequest getRequest = new GetRequest("hotel","36934");
//        // 发送查询文档请求
//        GetResponse getResponse = restHighLevelClient.get(getRequest, RequestOptions.DEFAULT);
//        // 解析查询结果
//        String sourceAsString = getResponse.getSourceAsString();
//        // 将string（json格式）转换为实体类
//        HotelDoc hotelDoc = JSON.parseObject(sourceAsString, HotelDoc.class);
//        System.out.println(hotelDoc);
//    }
//
//
//
//    // 索引库根据id增量修改文档
//    @Test
//    void testUpdateDoc() throws IOException {
//        UpdateRequest updateRequest = new UpdateRequest("hotel","36934");
//        updateRequest.doc(
//                "price",900
//        );
//        restHighLevelClient.update(updateRequest, RequestOptions.DEFAULT);
//    }
//
//
//    // 索引库根据id删除文档
//    @Test
//    void testDeleteDoc() throws IOException {
//        DeleteRequest deleteRequest = new DeleteRequest("hotel","36934");
//        restHighLevelClient.delete(deleteRequest, RequestOptions.DEFAULT);
//    }
//
//
//
//    // 批量新增文档到索引库
//    @Test
//    void testAddMoreDataToIndex() throws IOException {
//        // 查询Mysql数据库
//        List<Hotel> list = hotelService.list();
//        // 创建bulk请求（批量请求）
//        BulkRequest bulkRequest = new BulkRequest();
//        for (Hotel hotel : list) {
//            // for循环，将实体类进行转换
//            HotelDoc hotelDoc = new HotelDoc(hotel);
//            // 创建新增文档请求
//            IndexRequest indexRequest = new IndexRequest("hotel").id(hotelDoc.getId().toString());
//            // 新增文档请求添加数据
//            indexRequest.source(JSON.toJSONString(hotelDoc),XContentType.JSON);
//            // bulk请求增加请求
//            bulkRequest.add(indexRequest);
//        }
//        // bulk请求发送批量新增bulk请求
//        restHighLevelClient.bulk(bulkRequest, RequestOptions.DEFAULT);
//    }
//
//
//    ///  分布式搜索引擎   Elasticsearch查询 =================================================
//
//
//    // 查询Hotel索引库中所有的文档，并解析对应实体类打印！
//    @Test
//    void testQueryAllDoc() throws IOException {
//        // 1. 创建搜索对象
//        SearchRequest request = new SearchRequest("hotel");
//        // 2. 创建DSL语句，并进行搜索
//        request.source().query(QueryBuilders.matchAllQuery());
//        // 3. 发送请求，得到response
//        SearchResponse response = restHighLevelClient.search(request, RequestOptions.DEFAULT);
//
//        handleResponse(response);
//    }
//
//
//    // match查询
//    @Test
//    void testQueryAllDocByQuery() throws IOException {
//        SearchRequest request = new SearchRequest("hotel");
//        request.source().query(QueryBuilders.matchQuery("name","如家"));
//        SearchResponse response = restHighLevelClient.search(request, RequestOptions.DEFAULT);
//        handleResponse(response);
//    }
//
//
//    // boolean查询
//    @Test
//    void testBooleanQuery() throws IOException {
//        SearchRequest request = new SearchRequest("hotel");
//        BoolQueryBuilder boolQuery = QueryBuilders.boolQuery();
//        boolQuery.must(QueryBuilders.termQuery("score","45")); // term,精准查询
//        boolQuery.filter(QueryBuilders.rangeQuery("price").lt(900)); // range,范围查询(小于900)
//        request.source().query(boolQuery);
//        SearchResponse response = restHighLevelClient.search(request, RequestOptions.DEFAULT);
//        handleResponse(response);
//    }
//
//    // 分页，排序
//    @Test
//    void testPageAndSort() throws IOException {
//        int pageNum = 2, size = 10;
//        SearchRequest request = new SearchRequest("hotel");
//        request.source().query(QueryBuilders.matchAllQuery());
//        request.source().sort("price", SortOrder.ASC); // 排序
//        request.source().from((pageNum - 1) * size).size(size); // 分页
//        SearchResponse response = restHighLevelClient.search(request, RequestOptions.DEFAULT);
//        handleResponse(response);
//    }
//
//
//
//    // 高亮
//    @Test
//    void testHighlight() throws IOException {
//        SearchRequest request = new SearchRequest("hotel");
//        request.source().query(QueryBuilders.matchQuery("name","如家"));
//        request.source().highlighter(new HighlightBuilder()
//                .field("name") // 要高亮字段（这个字段中如果有搜索内容，这个字段中的内容就高亮）
//                .requireFieldMatch(false)); // 是否关联搜索字段，false,不关联
//        SearchResponse response = restHighLevelClient.search(request, RequestOptions.DEFAULT);
//        SearchHits hits = response.getHits();
//        // 4.1 获取总条数
//        long total = hits.getTotalHits().value;
//        System.out.println("总条数是：" + total);
//        // 4.2 解析hits
//        SearchHit[] hits1 = hits.getHits();
//        for (SearchHit hit : hits1) {
//            // 4.3 得到jsonStirng
//            String json = hit.getSourceAsString();
//            // 4.4 faster进行解析
//            HotelDoc hotelDoc = JSON.parseObject(json, HotelDoc.class);
//
//            Map<String, HighlightField> highlightFields = hit.getHighlightFields();
//            if (!CollectionUtils.isEmpty(highlightFields)) {
//                HighlightField name = highlightFields.get("name");
//                if (name != null) {
//                    String string = name.fragments()[0].string();
//                    hotelDoc.setName(string);
//                }
//
//            }
//            System.out.println(hotelDoc);
//
//        }
//    }
//
//
//
//
//  private void handleResponse(SearchResponse response) {
//      // 4. 解析respons结果
//      SearchHits hits = response.getHits();
//      // 4.1 获取总条数
//      long total = hits.getTotalHits().value;
//      System.out.println("总条数是：" + total);
//      // 4.2 解析hits
//      SearchHit[] hits1 = hits.getHits();
//      for (SearchHit hit : hits1) {
//          // 4.3 得到jsonStirng
//          String json = hit.getSourceAsString();
//          // 4.4 faster进行解析
//          HotelDoc hotelDoc = JSON.parseObject(json, HotelDoc.class);
//          System.out.println(hotelDoc);
//
//      }
//  }
//
//
//// 聚合功能 =========================================
//    @Test
//    public void testAggretion() throws IOException {
//        // 创建请求
//        SearchRequest request = new SearchRequest("hotel");
//        // 不展示query内容
//        request.source().size(0);
//        // 聚合DSL语句
//        request.source().aggregation(
//                AggregationBuilders
//                        .terms("brandAgg") // 聚合类型、聚合名称
//                        .field("brand") // 聚合字段
//                        .size(10) // 聚合数据个数
//        );
//        // 数据解析
//        SearchResponse response = restHighLevelClient.search(request, RequestOptions.DEFAULT);
//        Terms brandAgg = response.getAggregations().get("brandAgg");
//        brandAgg.getBuckets().forEach(bucket -> {
//            System.out.println(bucket.getKeyAsString());
//        });
//
//    }
//
//
//
//    // 旅游聚合
//    @Test
//    public void testTravel() throws IOException {
////        Map<String, List<String>> filters = hotelService.filters();
////        System.out.println(filters);
//    }
//
//
//
//
//
//    // 自动补全
//    @Test
//    public void testSuggestion() throws IOException {
//        // 创建搜索对象
//        SearchRequest request = new SearchRequest("hotel");
//        // 创建DSL
//        request.source().suggest(
//                new SuggestBuilder().addSuggestion(
//                        "suggestions", // 自定义名称
//                        SuggestBuilders.completionSuggestion(
//                                "suggestion" // 参与搜索字段
//                        )
//                                .prefix("h") // 搜索内容
//                                .size(100) // 大小
//                )
//        );
//        // 结果解析
//        SearchResponse response = restHighLevelClient.search(request, RequestOptions.DEFAULT);
//        Suggest suggest = response.getSuggest();
//        CompletionSuggestion suggestions = suggest.getSuggestion("suggestions");
//        List<CompletionSuggestion.Entry.Option> options = suggestions.getOptions();
//        for (CompletionSuggestion.Entry.Option option : options) {
//            CompletionSuggestion.Entry.Option option1 = option;
//            String string = option1.getText().toString(); // 最终解析的内容
//            System.out.println(string);
//        }
//
//    }
//
//
//
//







}
