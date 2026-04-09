package com.lovecheck.controller;

import com.lovecheck.common.result.Result;
import com.lovecheck.service.AuthService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Result<?> login(@RequestBody Map<String, String> request) {
        String code = request.get("code");
        Map<String, Object> result = authService.login(code);
        return Result.success(result);
    }

    @PostMapping("/refresh")
    public Result<?> refresh(@RequestBody Map<String, String> request) {
        String refreshToken = request.get("refreshToken");
        Map<String, Object> result = authService.refreshToken(refreshToken);
        return Result.success(result);
    }

    @PostMapping("/logout")
    public Result<?> logout(@RequestHeader("Authorization") String token) {
        authService.logout(token.substring(7));
        return Result.success();
    }

    @PutMapping("/user-info")
    public Result<?> updateUserInfo(@RequestBody Map<String, Object> request, @RequestAttribute("openid") String openid) {
        String nickName = (String) request.get("nickName");
        String avatarUrl = (String) request.get("avatarUrl");
        Integer gender = (Integer) request.get("gender");
        authService.updateUserInfo(openid, nickName, avatarUrl, gender);
        return Result.success();
    }
}
