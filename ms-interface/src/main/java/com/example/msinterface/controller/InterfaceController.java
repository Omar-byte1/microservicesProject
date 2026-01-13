package com.example.msinterface.controller;

import com.example.msinterface.client.BusinessAClient;
import com.example.msinterface.client.BusinessBClient;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/interface")
@RequiredArgsConstructor
public class InterfaceController {

    private final BusinessAClient businessAClient;
    private final BusinessBClient businessBClient;

    @GetMapping("/dashboard")
    public Map<String, Object> getDashboard() {
        Map<String, Object> dashboard = new HashMap<>();
        dashboard.put("ms-a-config", businessAClient.getConfig());
        dashboard.put("ms-b-response", businessBClient.getHelloFromA());
        return dashboard;
    }
}
