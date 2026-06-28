package com.notification_service.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SpendAlert {

    private String userId;
    private Double totalSpend;
    private Double limit;
    private String message;
}
