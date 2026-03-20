package com.sir.integration_service.consumer;

import com.sir.integration_service.config.AppConfig;
import com.sir.integration_service.service.TransformationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class OrderConsumer {
    private static final Logger logger = LoggerFactory.getLogger(OrderConsumer.class);
    private final TransformationService transformationService;

    public OrderConsumer(TransformationService transformationService) {
        this.transformationService = transformationService;
    }

    @RabbitListener(queues = AppConfig.QUEUE)
    public void consume(String message) {
        logger.info("🔄 INTEGRATION SERVICE - Order received from queue: {}", message);

        try {
            logger.info("⚙️  PROCESSING ORDER - Starting transformation...");
            transformationService.process(message);
            logger.info("✅ ORDER PROCESSED - Transformation completed successfully");
        } catch (Exception e) {
            logger.error("❌ ORDER PROCESSING FAILED - Error: {}", e.getMessage(), e);
        }
    }
}
