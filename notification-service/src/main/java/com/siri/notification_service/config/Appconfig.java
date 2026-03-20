package com.siri.notification_service.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;

public class Appconfig {
    public static final String NOTIFICATION_QUEUE = "notification.queue";

    @Bean
    public Queue notificationQueue() {
        return new Queue(NOTIFICATION_QUEUE, true);
    }
}
