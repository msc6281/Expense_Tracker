package com.notification_service.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.notification_service.constants.NotificationConstants;
import com.notification_service.model.SpendAlert;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AlertConsumer {

    private final WhatsAppService whatsAppService;
    private final ObjectMapper objectMapper;
    
    // Listens to spend-alerts topic
    @KafkaListener(
        topics = NotificationConstants.SPEND_ALERT_TOPIC,
        groupId = NotificationConstants.GROUP_ID
    )
    
    public void consumeAlert(String message) {
        try {
            log.info("Alert received: {}", message);

            // Parse JSON to SpendAlert object
            SpendAlert alert = objectMapper.readValue(message, SpendAlert.class);

            // Build WhatsApp message
            double exceeded = alert.getTotalSpend() - alert.getLimit();
            String whatsappMessage = String.format(
                    NotificationConstants.ALERT_MESSAGE_TEMPLATE,
                    alert.getUserId(),
                    alert.getTotalSpend(),
                    alert.getLimit(),
                    exceeded
            );
            // Send WhatsApp
            whatsAppService.sendMessage(whatsappMessage,alert.getUserId());
            log.info("WhatsApp alert sent for user: {}", alert.getUserId());

        } catch (Exception e) {
            log.error("Error processing alert: {}", e.getMessage());
        }
    }
	
}
