package com.processing_service.service;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.processing_service.entity.TransactionEntity;
import com.processing_service.model.Transaction;
import com.processing_service.repository.TransactionRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionConsumer {

    private final TransactionRepository transactionRepository;
    private final CategoryService categoryService;
    private final RedisService redisService;
    private final AlertProducer alertProducer;
    private final ObjectMapper objectMapper;
    
    @Value("${app.daily-limit}")
    private Double dailyLimit;
    
    @KafkaListener(topics = "raw-transactions", groupId = "processing-group")
    public void consume(String message) {
        try {
            log.info("Consumed from Kafka: {}", message);

            // Step 1 - Convert JSON to Transaction object
            Transaction transaction = objectMapper.readValue(message, Transaction.class);

            // Step 2 - Categorize
            String category = categoryService.categorize(transaction.getMerchant());
            log.info("Category: {} for merchant: {}", category, transaction.getMerchant());

            // Step 3 - Save to PostgreSQL
            TransactionEntity entity = TransactionEntity.builder()
                    .transactionId(transaction.getTransactionId())
                    .userId(transaction.getUserId())
                    .amount(transaction.getAmount())
                    .merchant(transaction.getMerchant())
                    .category(category)
                    .type(transaction.getType())
                    .description(transaction.getDescription())
                    .createdAt(LocalDateTime.now())
                    .build();

            transactionRepository.save(entity);
            log.info("Saved to DB: {}", transaction.getTransactionId());

            // Step 4 - Update Redis daily spend
            Double totalSpend = redisService.updateDailySpend(
                    transaction.getUserId(),
                    transaction.getAmount()
            );

            // Step 5 - Check daily limit
            if (totalSpend >= dailyLimit) {
                log.warn("Daily limit crossed for User: {} | Total: {}", 
                        transaction.getUserId(), totalSpend);
                alertProducer.sendAlert(transaction.getUserId(), totalSpend, dailyLimit);
            }

        } catch (Exception e) {
            log.error("Error processing transaction: {}", e.getMessage());
        }
    }
}
