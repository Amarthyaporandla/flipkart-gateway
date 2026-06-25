package com.flipkart.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class FlipkartGatewayApplication {

	public static void main(String[] args) {
		SpringApplication.run(FlipkartGatewayApplication.class, args);
	}

}
