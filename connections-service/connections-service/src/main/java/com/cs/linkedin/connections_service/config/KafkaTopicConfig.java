package com.cs.linkedin.connections_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Author: Shrikant Kundur
 * Created on: 20-04-2026 at 16:30
 * Description: [Write description here]
 */

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic sendConnectionRequestTopic()
    {
        return new NewTopic("send-connection-request-topic",3,(short)1);
    }


    @Bean
    public NewTopic acceptConnectionRequestTopic()
    {
        return new NewTopic("accept-connection-request-topic",3,(short)1);
    }

}
