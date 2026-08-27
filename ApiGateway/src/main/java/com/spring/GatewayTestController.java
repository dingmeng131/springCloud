package com.spring;

/**
 * @author: tianzihe
 * @date: 2025-12-03 - 11:55
 * @mail: maxtian123@hotmail.com
 * @info:
 */
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GatewayTestController {

    @GetMapping("/test")
    public String test() {
        return "网关测试端点 - 无需认证";
    }

    @GetMapping("/gateway/health")
    public String health() {
        return "网关服务运行正常";
    }
}