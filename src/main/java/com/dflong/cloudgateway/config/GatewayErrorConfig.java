package com.dflong.cloudgateway.config;

import feign.FeignException;
import org.springframework.boot.web.reactive.error.ErrorWebExceptionHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpStatus;
import reactor.core.publisher.Mono;

import java.util.concurrent.TimeoutException;

@Configuration
public class GatewayErrorConfig {

    @Bean
    @Order(-1)
    public ErrorWebExceptionHandler errorWebExceptionHandler() {
        return (exchange, ex) -> {
            // 处理Feign调用异常
            if (ex instanceof FeignException) {
                exchange.getResponse().setStatusCode(HttpStatus.BAD_GATEWAY);
                return exchange.getResponse().writeWith(
                        Mono.just(exchange.getResponse().bufferFactory()
                                .wrap("服务调用失败".getBytes()))
                );
            }

            // 处理超时异常
            if (ex instanceof TimeoutException) {
                exchange.getResponse().setStatusCode(HttpStatus.GATEWAY_TIMEOUT);
                return exchange.getResponse().writeWith(
                        Mono.just(exchange.getResponse().bufferFactory()
                                .wrap("请求超时".getBytes()))
                );
            }

            return Mono.error(ex);
        };
    }
}