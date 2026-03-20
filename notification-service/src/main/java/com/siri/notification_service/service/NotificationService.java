package com.siri.notification_service.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);
    
    public void sendNotification(String message) {
        logger.info("📧 SENDING EMAIL NOTIFICATION");
        logger.info("📨 Email Content: {}", message);

        // Simulate email sending
        logger.info("✅ EMAIL SENT SUCCESSFULLY");

        // Simulate SMS
        logger.info("📱 SENDING SMS NOTIFICATION");
        logger.info("📲 SMS Content: {}", message);
        logger.info("✅ SMS SENT SUCCESSFULLY");
        
        logger.info("🎉 ALL NOTIFICATIONS COMPLETED");
    }
}
