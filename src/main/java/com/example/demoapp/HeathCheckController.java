package com.example.demoapp;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/health")
public class HeathCheckController {

    @GetMapping("/local")
    public String healthCheck() {
        return "Application is running!";
    }
}
