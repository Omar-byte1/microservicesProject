package com.example.msbusinessb.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "ms-business-a")
public interface BusinessAClient {

    @GetMapping("/api/business-a/hello")
    String hello();
}
