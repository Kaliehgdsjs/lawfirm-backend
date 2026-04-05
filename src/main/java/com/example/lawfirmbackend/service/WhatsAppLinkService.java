package com.example.lawfirmbackend.service;

import com.example.lawfirmbackend.dto.InquiryRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.util.UriUtils;

import java.nio.charset.StandardCharsets;

@Service
public class WhatsAppLinkService {

    @Value("${app.whatsapp.number:919999999999}")
    private String whatsappNumber;

    public String buildWhatsAppUrl(InquiryRequest request) {
        String message = String.format(
                "New legal enquiry\nName: %s\nPhone: %s\nArea of Law: %s",
                sanitize(request.getName()),
                sanitize(request.getPhoneNumber()),
                sanitize(request.getAreaOfLaw())
        );

        String encodedMessage = UriUtils.encode(message, StandardCharsets.UTF_8);
        return "https://wa.me/" + normalizeWhatsAppNumber(whatsappNumber) + "?text=" + encodedMessage;
    }

    private String normalizeWhatsAppNumber(String number) {
        return number.replaceAll("[^0-9]", "");
    }

    private String sanitize(String value) {
        return value == null ? "" : value.trim();
    }
}
