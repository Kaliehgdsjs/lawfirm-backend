package com.example.lawfirmbackend.controller;

import com.example.lawfirmbackend.dto.InquiryRequest;
import com.example.lawfirmbackend.dto.InquiryResponse;
import com.example.lawfirmbackend.service.WhatsAppLinkService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inquiries")
public class InquiryController {

    private final WhatsAppLinkService whatsAppLinkService;

    public InquiryController(WhatsAppLinkService whatsAppLinkService) {
        this.whatsAppLinkService = whatsAppLinkService;
    }

    @PostMapping("/whatsapp-link")
    public ResponseEntity<InquiryResponse> createWhatsAppLink(@Valid @RequestBody InquiryRequest request) {
        String whatsappUrl = whatsAppLinkService.buildWhatsAppUrl(request);
        InquiryResponse response = new InquiryResponse(
                "success",
                "WhatsApp link generated successfully.",
                whatsappUrl
        );
        return ResponseEntity.ok(response);
    }
}
