package com.example.mongoDbAsConfigServer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class MongoDbAsConfigServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MongoDbAsConfigServerApplication.class, args);
	}



}
