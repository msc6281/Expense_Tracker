package com.processing_service.constants;

import java.util.List;
import java.util.Map;
public class TransactionConstants {
	

    // Category Names
    public static final String FOOD          = "FOOD";
    public static final String SHOPPING      = "SHOPPING";
    public static final String TRAVEL        = "TRAVEL";
    public static final String ENTERTAINMENT = "ENTERTAINMENT";
    public static final String HEALTH        = "HEALTH";
    public static final String OTHERS        = "OTHERS";

    // Merchants mapped to category
    public static final Map<String, List<String>> CATEGORY_MERCHANTS = Map.of(
        FOOD,          List.of("swiggy", "zomato", "dominos", "mcdonalds"),
        SHOPPING,      List.of("amazon", "flipkart", "myntra", "meesho"),
        TRAVEL,        List.of("uber", "ola", "rapido", "irctc"),
        ENTERTAINMENT, List.of("netflix", "spotify", "hotstar", "prime"),
        HEALTH,        List.of("hospital", "pharmacy", "apollo", "medplus")
    );
    
    public static final String alertFormat = "{\"userId\":\"%s\",\"totalSpend\":%.2f,\"limit\":%.2f,\"message\":\"Daily limit crossed!\"}";
}
