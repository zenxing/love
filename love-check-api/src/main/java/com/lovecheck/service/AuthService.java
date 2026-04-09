package com.lovecheck.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lovecheck.common.exception.BusinessException;
import com.lovecheck.entity.User;
import com.lovecheck.mapper.UserMapper;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final UserMapper userMapper;
    private final WxService wxService;

    @Value("${jwt.secret}")
    private String secret;
    @Value("${jwt.access-token-expire}")
    private Long accessTokenExpire;
    @Value("${jwt.refresh-token-expire}")
    private Long refreshTokenExpire;

    public AuthService(UserMapper userMapper, WxService wxService) {
        this.userMapper = userMapper;
        this.wxService = wxService;
    }

    public Map<String, Object> login(String code) {
        String openid = wxService.getOpenid(code);
        if (openid == null) {
            throw new BusinessException(1001, "微信登录失败");
        }

        User user = userMapper.selectOne(new QueryWrapper<User>().eq("openid", openid));
        if (user == null) {
            user = new User();
            user.setOpenid(openid);
            user.setStatus(0);
            user.setCreatedAt(LocalDateTime.now());
            user.setUpdatedAt(LocalDateTime.now());
            userMapper.insert(user);
        }

        String accessToken = generateToken(openid, user.getId(), accessTokenExpire);
        String refreshToken = generateToken(openid, user.getId(), refreshTokenExpire);

        Map<String, Object> result = new HashMap<>();
        result.put("accessToken", accessToken);
        result.put("refreshToken", refreshToken);
        result.put("expiresIn", accessTokenExpire);

        Map<String, Object> userInfo = new HashMap<>();
        userInfo.put("openid", user.getOpenid());
        userInfo.put("nickName", user.getNickName());
        userInfo.put("avatarUrl", user.getAvatarUrl());
        userInfo.put("isBinded", user.getCoupleId() != null);
        userInfo.put("coupleId", user.getCoupleId());
        result.put("userInfo", userInfo);

        return result;
    }

    private String generateToken(String openid, Long userId, Long expire) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("openid", openid);
        claims.put("userId", userId);
        claims.put("exp", new Date(System.currentTimeMillis() + expire * 1000));

        return Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS256, secret.getBytes())
                .compact();
    }

    public Map<String, Object> refreshToken(String refreshToken) {
        try {
            Claims claims = Jwts.parser()
                    .setSigningKey(secret.getBytes())
                    .parseClaimsJws(refreshToken)
                    .getBody();

            String openid = (String) claims.get("openid");
            Long userId = (Long) claims.get("userId");

            String newAccessToken = generateToken(openid, userId, accessTokenExpire);
            String newRefreshToken = generateToken(openid, userId, refreshTokenExpire);

            Map<String, Object> result = new HashMap<>();
            result.put("accessToken", newAccessToken);
            result.put("refreshToken", newRefreshToken);
            result.put("expiresIn", accessTokenExpire);

            return result;
        } catch (Exception e) {
            throw new BusinessException(1001, "刷新 Token 失败");
        }
    }

    public void logout(String token) {
        
    }

    public void updateUserInfo(String openid, String nickName, String avatarUrl, Integer gender) {
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("openid", openid));
        if (user != null) {
            user.setNickName(nickName);
            user.setAvatarUrl(avatarUrl);
            user.setGender(gender);
            user.setUpdatedAt(LocalDateTime.now());
            userMapper.updateById(user);
        }
    }
}
