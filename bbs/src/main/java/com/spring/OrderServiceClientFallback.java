package com.spring;

import org.springframework.stereotype.Component;

/**
 * @author: tianzihe
 * @date: 2025/12/18 - 15:51
 * @mail: riyue123@hotmail.com
 * @info:
 */
@Component
public class OrderServiceClientFallback implements OrderServiceClient {
    @Override
    public String exGetWeb(int current, int limit) {
        return "OrderService 服务暂时不可用，这是降级数据：" + "第" + current + "页，" + limit + "条数据";
    }
}
