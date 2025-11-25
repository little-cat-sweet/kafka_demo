package com.hongyun.kafka_demo.config;

import org.apache.kafka.clients.admin.AdminClientConfig;
import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaAdmin;

import java.util.HashMap;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public KafkaAdmin kafkaAdmin() {
        var configs = new HashMap<String, Object>();
        configs.put(AdminClientConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        return new KafkaAdmin(configs);
    }

    @Bean
    public NewTopic topic1() {
        return TopicBuilder.name("demo-topic").partitions(3).replicas(1).build();
    }

    @Bean
    public NewTopic topicJson() {
        return TopicBuilder.name("json-topic").partitions(3).replicas(1).build();
    }

    @Bean
    public NewTopic topicOrder() {
        return TopicBuilder.name("order-topic").partitions(6).replicas(1).build();
    }

    @Bean
    public NewTopic topicDlq() {
        return TopicBuilder.name("dlq-topic").partitions(1).replicas(1).build();
    }
}
