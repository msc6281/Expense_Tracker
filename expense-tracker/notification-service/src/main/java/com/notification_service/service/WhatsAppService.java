package com.notification_service.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Service
public class WhatsAppService {

    @Value("${app.whatsapp.phone}")
    private String phone;

    @Value("${app.whatsapp.apikey}")
    private String apiKey;

    @Value("${app.whatsapp.url}")
    private String whatsappUrl;
    
    @Value("${app.whatsapp.enabled}")
    private boolean whatsappEnabled;

    private final RestTemplate restTemplate = new RestTemplate();
    
    public void sendMessage(String message, String userId) {

        if (whatsappEnabled) {
            // Real Meta API call
            callMetaAPI(message);
        } else {
            // Mock for demo
            log.info("==============================");
            log.info("📱 WHATSAPP MESSAGE SENT!");
            log.info("To User : {}", userId);
            log.info("Message : {}", message);
            log.info("==============================");
        }
    }
    private void callMetaAPI(String message) {
        try {
            // Build URL with query params
            String url = UriComponentsBuilder.fromHttpUrl(whatsappUrl)
                    .queryParam("phone", phone)
                    .queryParam("text", message)
                    .queryParam("apikey", apiKey)
                    .toUriString();

            String response = restTemplate.getForObject(url, String.class);
            log.info("WhatsApp response: {}", response);

        } catch (Exception e) {
            log.error("Failed to send WhatsApp message: {}", e.getMessage());
        }
    }
}
