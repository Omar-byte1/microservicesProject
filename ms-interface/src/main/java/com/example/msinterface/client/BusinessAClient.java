package com.example.msinterface.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "ms-business-a")
public interface BusinessAClient {

    @GetMapping("/api/business-a/config")
    int getConfig();
}
