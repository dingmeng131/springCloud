package com.spring.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.oauth2.config.annotation.web.configuration.EnableResourceServer;
import org.springframework.security.oauth2.config.annotation.web.configuration.ResourceServerConfigurerAdapter;
import org.springframework.security.oauth2.provider.token.store.JwtAccessTokenConverter;
import org.springframework.security.oauth2.provider.token.store.JwtTokenStore;

/**
 * @author: tianzihe
 * @date: 2025-12-03 - 9:25
 * @mail: maxtian123@hotmail.com
 * @info:
 */

@Configuration
@EnableResourceServer
public class ResourceServerConfig extends ResourceServerConfigurerAdapter {

    @Value("${jwt.signing.key}")
    private String jwtSigningKey;

    // 关键：提供JWT转换器Bean，资源服务器将用它来解析和验证令牌
    @Bean
    public JwtAccessTokenConverter accessTokenConverter() {
        JwtAccessTokenConverter converter = new JwtAccessTokenConverter();
        converter.setSigningKey(jwtSigningKey); // 设置与auth-service相同的签名密钥
        return converter;
    }

    // 可选：如果你明确想使用JWT本地验证（推荐），可以配置一个TokenStore
    @Bean
    public JwtTokenStore tokenStore() {
        return new JwtTokenStore(accessTokenConverter());
    }

    @Override
    public void configure(HttpSecurity http) throws Exception {
        http
                // 1. 开始配置“请求授权”
                .authorizeRequests()
                // 1.1 在这里定义具体规则 (使用换行和缩进保持清晰)
                .antMatchers("/bbs/**").permitAll()
                .antMatchers("/static/**").permitAll()
                .antMatchers("/css/**", "/js/**", "/images/**").permitAll()
                .antMatchers("/bbs/user/**").authenticated()
                .antMatchers("/bbs/api/**").authenticated()
                // 1.2 定义默认规则，这是 authorizeRequests() 部分的结束
                .anyRequest().permitAll()
                // 2. 使用 .and() 结束“请求授权”部分，并切换到下一个配置模块
                .and()
                // 3. 开始配置“CSRF”
                .csrf()
                .disable(); // 禁用CSRF
    }
}