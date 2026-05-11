//package com.dflong.cloudgateway.config;
//
//import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
//import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import reactor.core.publisher.Mono;
//
//@Configuration
//public class RateLimiterConfig {
//
//    @Bean
//    public KeyResolver userKeyResolver() {
//        // 按用户限流
//        return exchange -> Mono.just(
//                exchange.getRequest().getQueryParams().getFirst("userId")
//        );
//    }
//
//    @Bean
//    public RedisRateLimiter redisRateLimiter() {
//        // 每秒10个请求，令牌桶容量20
//        return new RedisRateLimiter(10, 20);
//    }
//}
