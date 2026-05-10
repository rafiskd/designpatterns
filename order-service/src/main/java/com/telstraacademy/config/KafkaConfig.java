package com.telstraacademy.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import static com.telstraacademy.common.KafkaConfigProperties.ORDER_BOOKING_EVENTS_TOPIC;

@Configuration
public class KafkaConfig {


    @Bean
    public NewTopic createTransactionTopic() {
        return new NewTopic(ORDER_BOOKING_EVENTS_TOPIC, 3, (short) 1);
    }


}