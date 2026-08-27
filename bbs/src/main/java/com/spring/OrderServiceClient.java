package com.spring;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * @author: tianzihe
 * @date: 2025/12/18 - 16:02
 * @mail: riyue123@hotmail.com
 * @info:
 */
@FeignClient(name = "OrderService",fallback = OrderServiceClientFallback.class)
public interface OrderServiceClient {
    @GetMapping("/order/exget")
    public String exGetWeb(
            @RequestParam(name="current",defaultValue = "1")int  current,
            @RequestParam(name="limit",defaultValue = "10")int limit
    );
}
