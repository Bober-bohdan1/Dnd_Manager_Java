package com.dnd.manager;

import com.dnd.utils.properties.JwtProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

@SpringBootApplication(scanBasePackages = "com.dnd")
@EnableConfigurationProperties(JwtProperties.class)
public class DndManagerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DndManagerApplication.class, args);
    }
}