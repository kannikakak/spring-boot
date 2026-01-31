package com.chetraseng.taskflow_api.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping("/api/test")
    public String testEndpoint() {
        return "Test endpoint is working!";
    }
}