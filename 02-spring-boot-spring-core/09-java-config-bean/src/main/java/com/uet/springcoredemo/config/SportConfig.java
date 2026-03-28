package com.uet.springcoredemo.config;

import com.uet.springcoredemo.common.Coach;
import com.uet.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    @Bean("aquatic")
    public Coach swimCoach() {
        return new SwimCoach();
    } // define bean name as "aquatic", if not, default bean name is method name "swimCoach"
}
