package com.example.lawfirmbackend.controller;

import com.example.lawfirmbackend.dto.SiteConfigResponse;
import com.example.lawfirmbackend.service.SiteConfigService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class SiteController {

    private final SiteConfigService siteConfigService;

    public SiteController(SiteConfigService siteConfigService) {
        this.siteConfigService = siteConfigService;
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> health() {
        return ResponseEntity.ok(Map.of("status", "UP"));
    }

    @GetMapping("/site-config")
    public ResponseEntity<SiteConfigResponse> siteConfig() {
        return ResponseEntity.ok(siteConfigService.getSiteConfig());
    }
}
