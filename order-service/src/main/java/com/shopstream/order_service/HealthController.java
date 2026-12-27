package com.shopstream.order_service;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HealthController {

    @GetMapping("/api/health")
    public String health()
    {
        return "ShopStream Order Service is running!";
    }
}
