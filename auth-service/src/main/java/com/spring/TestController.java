package com.spring;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "This is a public endpoint - 可直接访问";
    }

    @GetMapping("/secure")
    public String secureEndpoint() {
        return "This is a secure endpoint - 需要认证";
    }

    @GetMapping("/info")
    public String info() {
        return "Auth Service Info - Version 1.0";
    }

    @GetMapping("/health")
    public String health() {
        return "{\"status\":\"UP\",\"service\":\"auth-service\"}";
    }
}