package com.deepesh.bookmanagementservice.controller;


import com.deepesh.bookmanagementservice.AppDetailsConfig;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AppDetailsController {

    private final AppDetailsConfig config;

    public AppDetailsController(AppDetailsConfig config) {
        this.config = config;
    }

    @GetMapping("/config")
    public AppDetailsConfig getConfigValues() {
        return config;
    }
}