package com.processing_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MonthlyReport {

    private String userId;
    private String month;          
    private Double totalSpend;
    private Integer totalTransactions;
    private Double foodSpend;
    private Double shoppingSpend;
    private Double travelSpend;
    private Double entertainmentSpend;
    private Double healthSpend;
    private Double othersSpend;
}
