package com.dflong.cloudgateway.config;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.annotation.Order;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Component
@Order(-1)
public class AuthFilter implements GlobalFilter {

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        // 1. 获取请求
        ServerHttpRequest request = exchange.getRequest();
        System.out.println(request.getURI());
        // 2. 认证逻辑
//        String token = request.getHeaders().getFirst("Authorization");
//        if (StringUtils.isBlank(token)) {
//            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
//            return exchange.getResponse().setComplete();
//        }

        // 3. 验证 token
//        if (!verifyToken(token)) {
//            exchange.getResponse().setStatusCode(HttpStatus.FORBIDDEN);
//            return exchange.getResponse().setComplete();
//        }

        // 4. 添加用户信息到请求头
//        ServerHttpRequest newRequest = request.mutate()
//                .header("X-User-Id", extractUserId(token))
//                .build();

        return chain.filter(exchange.mutate()
//                .request(newRequest)
                .build());
    }
}
