package com.processing_service.model;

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
    private String merchant;
    private String type;
    private String timestamp;
    private String description;
}
