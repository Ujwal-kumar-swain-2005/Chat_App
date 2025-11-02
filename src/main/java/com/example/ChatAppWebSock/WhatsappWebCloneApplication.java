package com.example.ChatAppWebSock;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class WhatsappWebCloneApplication {

    public static void main(String[] args) {
        SpringApplication.run(WhatsappWebCloneApplication.class, args);
    }

}
