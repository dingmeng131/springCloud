package com.spring;

import com.netflix.zuul.ZuulFilter;
import com.netflix.zuul.context.RequestContext;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import javax.servlet.http.HttpServletRequest;
import java.util.Arrays;
import java.util.List;

@Component
public class AuthenticationFilter extends ZuulFilter {

    @Value("${jwt.signing.key}")
    private String jwtSigningKey;

    // 修复白名单路径 - 注意网关路由配置
    private static final List<String> WHITE_LIST = Arrays.asList(
            "/auth/oauth/token",         // 注意：这里要去掉 service-name，因为 strip-prefix=true
            "/auth-service/oauth/token", // 同时保留带服务名的路径，以防万一
            "/user/api/public/",         // user-service 的公开接口
            "/test",                     // 测试端点
            "/test/",                    // 测试端点
            "/test/**",                  // 测试端点所有子路径
            "/actuator/health",          // 健康检查
            "/actuator/info",            // 服务信息
            "/gateway/health"            // 网关健康检查
    );

    /**
     * 过滤器类型：pre, route, post, error
     * pre：在请求被路由之前执行，用于身份验证、日志记录等。
     */
    @Override
    public String filterType() {
        return "pre";
    }

    /**
     * 过滤器的执行顺序，数值越小优先级越高
     */
    @Override
    public int filterOrder() {
        return 0; // 设为最高优先级，最先执行
    }

    /**
     * 判断该过滤器是否需要执行
     */
    @Override
    public boolean shouldFilter() {
        RequestContext ctx = RequestContext.getCurrentContext();
        HttpServletRequest request = ctx.getRequest();
        String requestPath = request.getRequestURI();

        // 打印调试信息
        System.out.println("=== 网关过滤器检查 ===");
        System.out.println("请求路径: " + requestPath);
        System.out.println("白名单: " + WHITE_LIST);

        // 检查请求路径是否在白名单内
        for (String whitePath : WHITE_LIST) {
            // 使用更灵活的路径匹配
            if (matchesPath(requestPath, whitePath)) {
                System.out.println("路径 " + requestPath + " 在白名单中，跳过认证");
                return false;
            }
        }

        System.out.println("路径 " + requestPath + " 需要认证");
        return true;
        // 临时返回 false，禁用过滤器
//        System.out.println("=== 临时禁用过滤器 ===");
//        return false;
    }

    /**
     * 路径匹配方法
     */
    private boolean matchesPath(String requestPath, String pattern) {
        // 精确匹配
        if (requestPath.equals(pattern)) {
            return true;
        }

        // 前缀匹配（以/结尾的模式）
        if (pattern.endsWith("/") && requestPath.startsWith(pattern)) {
            return true;
        }

        // Ant风格匹配（包含**）
        if (pattern.contains("**")) {
            String prefix = pattern.replace("**", "");
            return requestPath.startsWith(prefix);
        }

        return false;
    }

    /**
     * 过滤器的核心逻辑
     */
    @Override
    public Object run() {
        RequestContext ctx = RequestContext.getCurrentContext();
        HttpServletRequest request = ctx.getRequest();

        System.out.println("=== 执行JWT认证 ===");
        System.out.println("请求方法: " + request.getMethod());
        System.out.println("请求URL: " + request.getRequestURL());

        // 1. 从请求头获取Token
        String authHeader = request.getHeader("Authorization");
        System.out.println("Authorization Header: " + authHeader);

        if (StringUtils.isEmpty(authHeader) || !authHeader.startsWith("Bearer ")) {
            // 终止转发，返回401状态码
            ctx.setSendZuulResponse(false);
            ctx.setResponseStatusCode(HttpStatus.UNAUTHORIZED.value());
            ctx.setResponseBody("{\"code\": 401, \"message\": \"Missing or invalid Authorization header\"}");
            ctx.getResponse().setContentType("application/json;charset=UTF-8");
            System.out.println("认证失败: 缺少或无效的Authorization头");
            return null;
        }

        String token = authHeader.substring(7); // 去掉"Bearer "前缀
        System.out.println("JWT Token: " + token.substring(0, Math.min(20, token.length())) + "...");

        try {
            // 2. 解析并验证JWT令牌
            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(jwtSigningKey.getBytes())
                    .build()
                    .parseClaimsJws(token)
                    .getBody();

            // 3. 验证通过，将用户信息放入请求头，传递给下游微服务
            String username = claims.getSubject();
            System.out.println("认证成功，用户: " + username);

            // 使用 zuul 的请求上下文添加自定义请求头
            ctx.addZuulRequestHeader("X-User-Name", username);
            // 如果需要，也可以添加角色等信息
            // ctx.addZuulRequestHeader("X-User-Roles", claims.get("authorities", String.class));

        } catch (Exception e) {
            System.out.println("认证失败: " + e.getMessage());
            e.printStackTrace();

            ctx.setSendZuulResponse(false);
            ctx.setResponseStatusCode(HttpStatus.UNAUTHORIZED.value());
            ctx.setResponseBody("{\"code\": 401, \"message\": \"Invalid or expired token: " + e.getMessage() + "\"}");
            ctx.getResponse().setContentType("application/json;charset=UTF-8");
        }
        return null;
    }
}