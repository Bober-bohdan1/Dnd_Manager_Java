package com.dnd.manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication(scanBasePackages = "com.dnd")
public class DndManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DndManagerApplication.class, args);
    }
}