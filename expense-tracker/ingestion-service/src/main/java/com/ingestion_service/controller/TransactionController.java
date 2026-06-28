package com.ingestion_service.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.ingestion_service.model.Transaction;
import com.ingestion_service.service.TransactionProducer;

import java.time.LocalDateTime;
import java.util.UUID;

@RestController
@RequestMapping("/api/transaction")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionProducer transactionProducer;

    @PostMapping
    public ResponseEntity<String> submitTransaction(@RequestBody Transaction transaction) {

        // Auto-generate ID and timestamp if not provided
        transaction.setTransactionId(UUID.randomUUID().toString());
        transaction.setTimestamp(LocalDateTime.now().toString());

        transactionProducer.publish(transaction);

        return ResponseEntity.ok("Transaction submitted: " + transaction.getTransactionId());
    }
}
