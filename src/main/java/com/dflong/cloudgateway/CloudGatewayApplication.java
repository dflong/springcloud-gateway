package com.dflong.cloudgateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
//@MapperScan("com.dflong.cloudgateway.mapper")
@EnableDiscoveryClient
//@EnableFeignClients
//@EnableDubbo(scanBasePackages = "com.dflong.storegoods.rpc")
public class CloudGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(CloudGatewayApplication.class, args);
	}

}
