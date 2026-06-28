package com.ingestion_service.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.ingestion_service.model.Transaction;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionProducer {

    private static final String TOPIC = "raw-transactions";

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void publish(Transaction transaction) {
        try {
            String message = objectMapper.writeValueAsString(transaction);
            kafkaTemplate.send(TOPIC, transaction.getUserId(), message);
            log.info("Published transaction to Kafka: {}", transaction.getTransactionId());
        } catch (Exception e) {
            log.error("Failed to publish transaction: {}", e.getMessage());
            throw new RuntimeException("Kafka publish failed", e);
        }
    }
}
