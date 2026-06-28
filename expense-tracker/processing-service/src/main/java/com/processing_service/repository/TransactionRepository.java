package com.processing_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

import com.processing_service.entity.TransactionEntity;

@Repository
public interface TransactionRepository extends JpaRepository<TransactionEntity, String>{

    List<TransactionEntity> findByUserIdAndCreatedAtBetween(
            String userId,
            LocalDateTime start,
            LocalDateTime end
    );

    // Get all distinct userIds
    @Query("SELECT DISTINCT t.userId FROM TransactionEntity t")
    List<String> findAllDistinctUserIds();

    // Fetch all transactions for all users in date range
    @Query("SELECT t FROM TransactionEntity t WHERE t.createdAt BETWEEN :start AND :end")
    List<TransactionEntity> findAllByDateRange(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}
