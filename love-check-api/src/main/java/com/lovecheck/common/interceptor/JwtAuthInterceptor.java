package com.lovecheck.common.interceptor;

import com.lovecheck.common.exception.BusinessException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class JwtAuthInterceptor implements HandlerInterceptor {

    @Value("${jwt.secret}")
    private String secret;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        // 跳过登录接口
        String uri = request.getRequestURI();
        if (uri.contains("/auth/login") || uri.contains("/auth/refresh")) {
            return true;
        }

        // 获取 Authorization 头
        String token = request.getHeader("Authorization");
        if (token == null || !token.startsWith("Bearer ")) {
            throw new BusinessException(1001, "未登录或 Token 无效");
        }

        // 解析 Token
        token = token.substring(7);
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(secret.getBytes())
                    .parseClaimsJws(token)
                    .getBody();
            
            // 将用户信息存入请求
            request.setAttribute("openid", claims.get("openid"));
            request.setAttribute("userId", claims.get("userId"));
            return true;
        } catch (Exception e) {
            throw new BusinessException(1001, "未登录或 Token 无效");
        }
    }
}
