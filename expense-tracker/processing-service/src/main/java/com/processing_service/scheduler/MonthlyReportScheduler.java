package com.processing_service.scheduler;

import com.processing_service.constants.TransactionConstants;
import com.processing_service.entity.TransactionEntity;
import com.processing_service.model.MonthlyReport;
import com.processing_service.repository.TransactionRepository;
import com.processing_service.service.MonthlyReportPublisher;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Component
@RequiredArgsConstructor
public class MonthlyReportScheduler {

	private final TransactionRepository transactionRepository;
    private final MonthlyReportPublisher monthlyReportPublisher;

    // Runs at 9:00 AM on 1st of every month
    @Scheduled(cron = "0 0 9 1 * *")
    public void generateAndPublishMonthlyReports() {
        log.info("Monthly report scheduler triggered!");

        // Get last month's date range
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime start = now.minusMonths(1)
                .withDayOfMonth(1)
                .withHour(0).withMinute(0).withSecond(0);
        LocalDateTime end = now.withDayOfMonth(1)
                .withHour(0).withMinute(0).withSecond(0);
        
        String monthName = start.getMonth()
                .getDisplayName(TextStyle.FULL, Locale.ENGLISH).toUpperCase()
                + "-" + start.getYear();

        log.info("Generating report for month: {}", monthName);
        
        List<TransactionEntity> allTransactions =
                transactionRepository.findAllByDateRange(start, end);

        if (allTransactions.isEmpty()) {
            log.info("No transactions found for {}", monthName);
            return;
        }
        
        Map<String, List<TransactionEntity>> byUser = allTransactions
                .stream()
                .collect(Collectors.groupingBy(TransactionEntity::getUserId));

        // Generate report per user
        byUser.forEach((userId, transactions) -> {
            MonthlyReport report = buildReport(userId, monthName, transactions);
            monthlyReportPublisher.publish(report);
        });
    }
    
  private MonthlyReport buildReport(String userId,String month,List<TransactionEntity> transactions) {
    	
        Double totalSpend = transactions.stream()
                .filter(t -> "DEBIT".equals(t.getType()))
                .mapToDouble(TransactionEntity::getAmount)
                .sum();

        // Category wise spend
        Map<String, Double> categorySpend = transactions.stream()
                .filter(t -> "DEBIT".equals(t.getType()))
                .collect(Collectors.groupingBy(
                        TransactionEntity::getCategory,
                        Collectors.summingDouble(TransactionEntity::getAmount)
                ));
        
        return MonthlyReport.builder()
                .userId(userId)
                .month(month)
                .totalSpend(totalSpend)
                .totalTransactions(transactions.size())
                .foodSpend(categorySpend.getOrDefault(TransactionConstants.FOOD, 0.0))
                .shoppingSpend(categorySpend.getOrDefault(TransactionConstants.SHOPPING, 0.0))
                .travelSpend(categorySpend.getOrDefault(TransactionConstants.TRAVEL, 0.0))
                .entertainmentSpend(categorySpend.getOrDefault(TransactionConstants.ENTERTAINMENT, 0.0))
                .healthSpend(categorySpend.getOrDefault(TransactionConstants.HEALTH, 0.0))
                .othersSpend(categorySpend.getOrDefault(TransactionConstants.OTHERS, 0.0))
                .build();
    }
}
