package com.koomemwenda;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Lessson1Application {

    public static void main(String[] args) {

        SpringApplication.run(Lessson1Application.class, args);
    }
    @GetMapping
    public String helloworld() {
        return "Hello world Spring Boot";
    }


}
