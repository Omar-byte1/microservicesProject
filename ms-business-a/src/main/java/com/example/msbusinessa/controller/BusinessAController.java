package com.example.msbusinessa.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/business-a")
@RefreshScope
public class BusinessAController {

    @Value("${mes-config-ms.commandes-last:0}")
    private int commandesLast;

    @GetMapping("/config")
    public int getConfig() {
        return commandesLast;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello from Business A";
    }
}
