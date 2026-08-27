package com.spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

/**
 * @author: tianzihe
 * @date: 2025-12-03 - 9:26
 * @mail: maxtian123@hotmail.com
 * @info:
 */
@RestController
@RequestMapping("/api")
public class UserGatewayController {

        // 获取当前用户名（从网关过滤器添加的请求头中获取）
        @GetMapping("/me")
        public String getCurrentUser(@RequestHeader("X-User-Name") String username) {
            return "当前登录用户: " + username;
        }

        // 更Spring的方式：从Security上下文中获取
        @GetMapping("/me/details")
        public Principal getCurrentUserDetails(Principal principal) {
            return principal; // 包含了用户名、权限等信息
        }

}
