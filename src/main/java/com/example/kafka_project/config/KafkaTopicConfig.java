package com.example.kafka_project.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic kafkaTopic(){
        return TopicBuilder.name("javaguides").build();
    }

    @Bean
    public NewTopic JSONkafkaTopic(){
        return TopicBuilder.name("javaguides_json").build();
    }

}
