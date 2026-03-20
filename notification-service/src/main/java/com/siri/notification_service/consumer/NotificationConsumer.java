package com.siri.notification_service.consumer;

import com.siri.notification_service.config.Appconfig;
import com.siri.notification_service.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationConsumer {
    private static final Logger logger = LoggerFactory.getLogger(NotificationConsumer.class);
    private final NotificationService notificationService;

    public NotificationConsumer(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @RabbitListener(queues = Appconfig.NOTIFICATION_QUEUE)
    public void receive(String message) {
        logger.info("📬 NOTIFICATION SERVICE - Received message: {}", message);

        notificationService.sendNotification(message);
        
        logger.info("✅ NOTIFICATION PROCESSED - Message handled successfully");
    }
}
