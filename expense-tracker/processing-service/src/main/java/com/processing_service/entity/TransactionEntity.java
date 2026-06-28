package com.processing_service.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "transactions")
public class TransactionEntity {

	    @Id
	    @Column(name = "transaction_id")
	    private String transactionId;

	    @Column(name = "user_id")
	    private String userId;

	    @Column(name = "amount")
	    private Double amount;

	    @Column(name = "merchant")
	    private String merchant;

	    @Column(name = "category")
	    private String category;

	    @Column(name = "type")
	    private String type;
	    
	    @Column(name = "created_at")
	    private LocalDateTime createdAt;

	    @Column(name = "description")
	    private String description;
	    
}
