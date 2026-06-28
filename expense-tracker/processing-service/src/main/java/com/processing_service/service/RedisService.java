package com.processing_service.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Duration;

@Slf4j
@Service
@RequiredArgsConstructor
public class RedisService {

	 private final RedisTemplate<String, String> redisTemplate;
	 
	    // Update daily spend and return total
	public Double updateDailySpend(String userId, Double amount) {
	    String key = "user:" + userId + ":daily:" + LocalDate.now();

	     redisTemplate.opsForValue().increment(key, amount.longValue());

	        // Set TTL of 2 days so old keys auto-delete
	     redisTemplate.expire(key, Duration.ofDays(2));

	     String value = redisTemplate.opsForValue().get(key);
	     Double total = value != null ? Double.parseDouble(value) : amount;

	     log.info("Redis - User: {} | Date: {} | Total Spend: {}",userId, LocalDate.now(), total);

	     return total;
	 }
	
    public Double getDailySpend(String userId) {
        String key = "user:" + userId + ":daily:" + LocalDate.now();
        String value = redisTemplate.opsForValue().get(key);
        return value != null ? Double.parseDouble(value) : 0.0;
    }
}
