package com.example.msbusinessb.controller;

import com.example.msbusinessb.client.BusinessAClient;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/business-b")
@RequiredArgsConstructor
public class BusinessBController {

    private final BusinessAClient businessAClient;

    @GetMapping("/hello-from-a")
    public String getHelloFromA() {
        return "Business B says: " + businessAClient.hello();
    }
}
