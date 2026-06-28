package com.processing_service.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.processing_service.model.MonthlyReport;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class MonthlyReportPublisher {

	private static final String TOPIC = "monthly-report";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void publish(MonthlyReport report) {
        try {
            String message = objectMapper.writeValueAsString(report);
            kafkaTemplate.send(TOPIC, report.getUserId(), message);
            log.info("Monthly report published for user: {}", report.getUserId());
        } catch (Exception e) {
            log.error("Failed to publish monthly report: {}", e.getMessage());
        }
    }
}
