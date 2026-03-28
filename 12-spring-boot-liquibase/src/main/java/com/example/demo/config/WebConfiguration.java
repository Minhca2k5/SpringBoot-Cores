package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.core.env.Profiles;
import org.springframework.beans.factory.annotation.Autowired;

@Configuration
public class WebConfiguration {

    @Autowired
    public WebConfiguration(Environment env) {
        // Optional: you can use the Environment to log or verify profiles
        if (env.acceptsProfiles(Profiles.of("h2"))) {
            System.out.println("✅ H2 Console enabled at /h2-console");
        }
    }
}
