package com.example.lawfirmbackend.service;

import com.example.lawfirmbackend.dto.SiteConfigResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class SiteConfigService {

    @Value("${app.firm.name:Your Law Firm}")
    private String firmName;

    @Value("${app.firm.headline:Clear legal guidance for individuals, families, and businesses.}")
    private String headline;

    @Value("${app.firm.short-description:We help clients with practical, focused legal support across key practice areas through a clean, responsive, professional platform.}")
    private String shortDescription;

    @Value("${app.whatsapp.number:919999999999}")
    private String whatsappNumber;

    @Value("${app.google.review.url:https://search.google.com/local/writereview?placeid=YOUR_GOOGLE_PLACE_ID}")
    private String googleReviewUrl;

    @Value("${app.contact.email:info@yourlawfirm.com}")
    private String contactEmail;

    @Value("${app.contact.phone:+91 99999 99999}")
    private String phoneNumber;

    @Value("${app.contact.address:Your Office Address, City, State, India}")
    private String address;

    @Value("${app.practice.areas:Corporate Law,Civil Litigation,Criminal Law,Family Law,Property Law,Employment Law,Arbitration,Taxation}")
    private String practiceAreas;

    @Value("${app.seo.keywords:law firm website,advocate near me,corporate lawyer,civil lawyer,family lawyer,property lawyer,legal consultation}")
    private String seoKeywords;

    public SiteConfigResponse getSiteConfig() {
        List<String> areaList = Arrays.stream(practiceAreas.split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .toList();

        List<String> keywordList = Arrays.stream(seoKeywords.split(","))
                .map(String::trim)
                .filter(value -> !value.isEmpty())
                .toList();

        return new SiteConfigResponse(
                firmName,
                headline,
                shortDescription,
                whatsappNumber,
                googleReviewUrl,
                contactEmail,
                phoneNumber,
                address,
                areaList,
                keywordList
        );
    }
}
