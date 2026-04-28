package com.cs.linkedin.posts_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Author: Shrikant Kundur
 * Created on: 19-04-2026 at 19:43
 * Description: [Write description here]
 */
@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic postCreatedTopic()
    {
        return new NewTopic("post-created-topic", 3, (short) 1);
    }

    @Bean
    public NewTopic postLikedTopic()
    {
        return new NewTopic("post-liked-topic", 3, (short) 1);
    }
}
