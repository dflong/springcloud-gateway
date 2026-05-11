package com.dflong.cloudgateway.config;

import com.alibaba.fastjson.JSON;
import com.alibaba.nacos.api.config.annotation.NacosConfigListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.route.RouteDefinition;
import org.springframework.cloud.gateway.route.RouteDefinitionWriter;
import org.springframework.context.annotation.Configuration;
import reactor.core.publisher.Mono;

import java.util.List;

@Configuration
public class DynamicRouteConfig {

    @Autowired
    private RouteDefinitionWriter routeDefinitionWriter;

    /**
     * 监听Nacos配置变化，更新路由
     */
    @NacosConfigListener(dataId = "gateway-routes", groupId = "DEFAULT_GROUP")
    public void onRouteChange(String configInfo) {
        // 解析路由配置
        List<RouteDefinition> routes = JSON.parseArray(configInfo, RouteDefinition.class);

        // 更新路由
        routes.forEach(route -> {
            routeDefinitionWriter.save(Mono.just(route)).subscribe();
        });
    }
}
