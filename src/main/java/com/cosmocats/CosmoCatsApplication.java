package com.cosmocats;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.TimeZone; // 👈 Не забудь цей імпорт

@SpringBootApplication
public class CosmoCatsApplication {

    public static void main(String[] args) {
        // 👇 ДОДАЙ ЦЕЙ РЯДОК НА САМИЙ ПОЧАТОК
        TimeZone.setDefault(TimeZone.getTimeZone("UTC"));

        SpringApplication.run(CosmoCatsApplication.class, args);
    }

}