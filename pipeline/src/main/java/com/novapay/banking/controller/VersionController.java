package com.novapay.banking.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class VersionController {

    @Value("${info.app.name}")
    private String application;

    @Value("${info.app.version}")
    private String version;

    @Value("${info.app.release}")
    private String release;

    @GetMapping("/version")
    public Map<String, String> getVersion() {
        return Map.of(
                "application", application,
                "version", version,
                "release", release
        );
    }
}