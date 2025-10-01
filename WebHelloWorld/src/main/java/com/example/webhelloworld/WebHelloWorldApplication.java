package com.example.webhelloworld;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@SpringBootApplication
public class WebHelloWorldApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebHelloWorldApplication.class, args);
        System.out.println("App: http://localhost:8080");
    }
}
