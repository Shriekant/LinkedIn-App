package com.cs.linkedin.posts_service.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Author: Shrikant Kundur
 * Created on: 12-04-2026 at 15:03
 * Description: [Write description here]
 */
@Configuration
public class AppConfig {

    @Bean
    public ModelMapper modelMapper()
    {
        return new ModelMapper();
    }
}
