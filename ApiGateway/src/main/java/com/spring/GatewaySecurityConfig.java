package com.spring;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
@Order(1)
public class GatewaySecurityConfig extends WebSecurityConfigurerAdapter {


        @Override
        protected void configure(HttpSecurity http) throws Exception {
            // 彻底禁用所有安全功能
            http
                    .authorizeRequests().anyRequest().permitAll() // 放行所有请求
                    .and()
                    .csrf().disable()
                    .httpBasic().disable()
                    .formLogin().disable()
                    .logout().disable();
            // 为了绝对确保，可以添加以下一行（可选）
            // http.requestMatchers().antMatchers("/**").authorizeRequests().anyRequest().permitAll();
        }
    }

