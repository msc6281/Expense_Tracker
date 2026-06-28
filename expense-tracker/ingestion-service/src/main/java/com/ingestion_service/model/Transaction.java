package com.ingestion_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {

    private String transactionId;
    private String userId;
    private Double amount;
    private String merchant;      // e.g. "Swiggy", "Amazon"
    private String type;          // DEBIT or CREDIT
    private String timestamp;     // "2024-01-27T10:30:00"
    private String description;   // optional note
}
