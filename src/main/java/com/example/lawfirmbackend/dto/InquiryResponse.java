package com.example.lawfirmbackend.dto;

public class InquiryResponse {

    private final String status;
    private final String message;
    private final String whatsappUrl;

    public InquiryResponse(String status, String message, String whatsappUrl) {
        this.status = status;
        this.message = message;
        this.whatsappUrl = whatsappUrl;
    }

    public String getStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }

    public String getWhatsappUrl() {
        return whatsappUrl;
    }
}
