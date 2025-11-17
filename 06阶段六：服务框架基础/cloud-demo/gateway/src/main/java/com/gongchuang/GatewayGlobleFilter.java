package com.gongchuang;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
// 全局过滤器：
// 对自己的业务进行过滤，自定义处理请求或返回数据
// 需求：判断参数中autorization是否是admin,不是就拦截

// 过滤器顺序，配置文件中，按照声明顺序从1递增；
// 如果相同，按照： defaultFilters > 路由过滤器 > globalFilter
@Order(-1) // 过滤顺序，数值越小，优先级越大（可能存在多个全局过滤器）
@Component
public class GatewayGlobleFilter implements GlobalFilter {
    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // 1. 获取请求
        ServerHttpRequest request = exchange.getRequest();
        // 2. 获取对应请求参数
        MultiValueMap<String, String> queryParams = request.getQueryParams();
        String authrization = queryParams.getFirst("authrization");
        System.out.println("请求参数是：" + queryParams);
        // 3. 判断是否符合条件
        if ("admin".equals(authrization)) {
            // 4. 符合，放行
            return chain.filter(exchange);
        }
        // 5. 不符合，配置响应参数，拦截
        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
        return exchange.getResponse().setComplete();
    }
}
