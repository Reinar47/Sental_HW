package ru.sental.bankkafkaproducer.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import java.util.Map;

@Configuration
public class KafkaConfig {

    @Value("${spring.kafka.producer.bank-producer-topic}")
    private String createdTopic;

    @Value("${spring.kafka.producer.partition-count}")
    private Integer partitionCount;

    @Value("${spring.kafka.producer.replica-count}")
    private Integer replicaCount;

    @Value("${spring.kafka.producer.retention-ms}")
    private String retentionMs;


    @Bean
    public NewTopic topic() {
        return TopicBuilder.name(createdTopic)
                .partitions(partitionCount)
                .replicas(replicaCount)
                .configs(Map.of(
                        "retention.ms", retentionMs))
                .config("min.insync.replicas", "2")
                .build();
    }

}
