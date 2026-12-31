package com.dnd.manager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication(scanBasePackages = "com.dnd")
@ConfigurationPropertiesScan
public class DndManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DndManagerApplication.class, args);
    }
}