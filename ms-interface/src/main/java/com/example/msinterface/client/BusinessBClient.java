package com.example.msinterface.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "ms-business-b")
public interface BusinessBClient {

    @GetMapping("/api/business-b/hello-from-a")
    String getHelloFromA();
}
