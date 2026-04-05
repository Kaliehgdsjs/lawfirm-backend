package com.example.lawfirmbackend.dto;

import java.util.List;

public class SiteConfigResponse {

    private final String firmName;
    private final String headline;
    private final String shortDescription;
    private final String whatsappNumber;
    private final String googleReviewUrl;
    private final String contactEmail;
    private final String phoneNumber;
    private final String address;
    private final List<String> practiceAreas;
    private final List<String> seoKeywords;

    public SiteConfigResponse(
            String firmName,
            String headline,
            String shortDescription,
            String whatsappNumber,
            String googleReviewUrl,
            String contactEmail,
            String phoneNumber,
            String address,
            List<String> practiceAreas,
            List<String> seoKeywords
    ) {
        this.firmName = firmName;
        this.headline = headline;
        this.shortDescription = shortDescription;
        this.whatsappNumber = whatsappNumber;
        this.googleReviewUrl = googleReviewUrl;
        this.contactEmail = contactEmail;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.practiceAreas = practiceAreas;
        this.seoKeywords = seoKeywords;
    }

    public String getFirmName() {
        return firmName;
    }

    public String getHeadline() {
        return headline;
    }

    public String getShortDescription() {
        return shortDescription;
    }

    public String getWhatsappNumber() {
        return whatsappNumber;
    }

    public String getGoogleReviewUrl() {
        return googleReviewUrl;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getAddress() {
        return address;
    }

    public List<String> getPracticeAreas() {
        return practiceAreas;
    }

    public List<String> getSeoKeywords() {
        return seoKeywords;
    }
}
