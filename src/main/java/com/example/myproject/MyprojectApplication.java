package com.example.myproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyprojectApplication {

    public static void main(String[] args) {
        System.out.println("启动成功!");
        SpringApplication.run(MyprojectApplication.class, args);
    }

}
