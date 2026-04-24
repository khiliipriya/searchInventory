package com.search.service.inventory.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader implements CommandLineRunner {
    
    @Override
    public void run(String... args) throws Exception {
        // Initialize any default data here
        System.out.println("Application started successfully!");
    }
}
