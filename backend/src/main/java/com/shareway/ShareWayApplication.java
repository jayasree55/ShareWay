package com.shareway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ShareWayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ShareWayApplication.class, args);
        System.out.println("===========================================");
        System.out.println(" ShareWay backend is running on port 8080");
        System.out.println(" API base: http://localhost:8080/api");
        System.out.println("===========================================");
    }
}
