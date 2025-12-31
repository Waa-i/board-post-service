package com.example.board.post;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@EnableDiscoveryClient
@SpringBootApplication
public class BoardPostServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(BoardPostServiceApplication.class, args);
    }

}
