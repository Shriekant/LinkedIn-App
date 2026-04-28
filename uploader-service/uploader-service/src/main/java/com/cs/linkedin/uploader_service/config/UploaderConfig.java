package com.cs.linkedin.uploader_service.config;

import com.cloudinary.Cloudinary;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/**
 * Author: Shrikant Kundur
 * Created on: 27-04-2026 at 17:43
 * Description: [Write description here]
 */
@Configuration
public class UploaderConfig {

    @Value("${cloudinary.cloud-name}")
    private String cloudName;

    @Value("${cloudinary.api-key}")
    private String apiKey;

    @Value("${cloudinary.api-secret}")
    private String secret;

    @Bean
    public Cloudinary cloudinary()
    {
        Map<String,String> configMap = Map.of(
                "cloud_name",cloudName,
                "api_key",apiKey,
                "api_secret",secret);

        return new Cloudinary(configMap);
    }
}
