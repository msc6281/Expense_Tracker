package com.notification_service.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.notification_service.constants.NotificationConstants;
import com.notification_service.model.MonthlyReport;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MonthlyReportConsumer {

    private final WhatsAppService whatsAppService;
    private final ObjectMapper objectMapper;

    @KafkaListener(
        topics = "monthly-report",
        groupId = "notification-group"
    )
    public void consumeMonthlyReport(String message) {
        try {
            log.info("Monthly report received: {}", message);

            MonthlyReport report = objectMapper.readValue(
                    message, MonthlyReport.class);

            String whatsappMessage = String.format(
                    NotificationConstants.MONTHLY_REPORT_TEMPLATE,
                    report.getUserId(),
                    report.getMonth(),
                    report.getTotalSpend(),
                    report.getTotalTransactions(),
                    report.getFoodSpend(),
                    report.getShoppingSpend(),
                    report.getTravelSpend(),
                    report.getEntertainmentSpend(),
                    report.getHealthSpend(),
                    report.getOthersSpend()
            );
            whatsAppService.sendMessage(report.getUserId(), whatsappMessage);
            log.info("Monthly report sent for user: {}", report.getUserId());

        } catch (Exception e) {
            log.error("Error processing monthly report: {}", e.getMessage());
        }
    }
}
