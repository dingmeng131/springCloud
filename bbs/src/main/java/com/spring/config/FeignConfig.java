package com.spring.config;

import feign.RequestInterceptor;
import feign.RequestTemplate;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import javax.servlet.http.HttpServletRequest;

@Configuration
public class FeignConfig {
    @Bean
    public RequestInterceptor requestInterceptor() {
        return new RequestInterceptor() {
            @Override
            public void apply(RequestTemplate template) {
                // 1. 从当前请求上下文中获取原始请求
                ServletRequestAttributes attributes = (ServletRequestAttributes)
                        RequestContextHolder.getRequestAttributes();
                if (attributes != null) {
                    HttpServletRequest request = attributes.getRequest();
                    // 2. 获取原始请求中的Authorization头
                    String authorizationHeader = request.getHeader("Authorization");
                    if (authorizationHeader != null) {
                        // 3. 将令牌头添加到Feign请求中
                        template.header("Authorization", authorizationHeader);
                    }
                }
            }
        };
    }
}