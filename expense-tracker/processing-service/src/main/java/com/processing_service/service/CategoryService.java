package com.processing_service.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.processing_service.constants.TransactionConstants;

@Service
public class CategoryService {

    public String categorize(String merchant) {
        if (merchant == null) return TransactionConstants.OTHERS;

        String m = merchant.toLowerCase();

        for (Map.Entry<String, List<String>> entry : 
        	TransactionConstants.CATEGORY_MERCHANTS.entrySet()) {

            String category = entry.getKey();
            List<String> merchants = entry.getValue();

            boolean matched = merchants.stream().anyMatch(m::contains);
            if (matched) return category;
        }

        return TransactionConstants.OTHERS;
    }
}
