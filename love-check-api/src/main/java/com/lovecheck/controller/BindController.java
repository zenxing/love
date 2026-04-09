package com.lovecheck.controller;

import com.lovecheck.common.result.Result;
import com.lovecheck.service.CoupleService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/bind")
public class BindController {

    private final CoupleService coupleService;

    public BindController(CoupleService coupleService) {
        this.coupleService = coupleService;
    }

    @PostMapping("/generate-code")
    public Result<?> generateCode(@RequestAttribute("openid") String openid) {
        String code = coupleService.generateInviteCode(openid);
        Map<String, Object> result = new HashMap<>();
        result.put("code", code);
        result.put("expireAt", LocalDateTime.now().plusHours(24).format(DateTimeFormatter.ISO_DATE_TIME));
        return Result.success(result);
    }

    @PostMapping("/verify-code")
    public Result<?> verifyCode(@RequestBody Map<String, String> request, @RequestAttribute("openid") String openid) {
        String code = request.get("code");
        coupleService.verifyInviteCode(code, openid);
        return Result.success();
    }

    @PostMapping("/unbind")
    public Result<?> unbind(@RequestAttribute("openid") String openid) {
        coupleService.unbind(openid);
        return Result.success();
    }

    @GetMapping("/status")
    public Result<?> getStatus(@RequestAttribute("openid") String openid) {
        boolean isBinded = coupleService.checkBindingStatus(openid);
        Map<String, Boolean> result = new HashMap<>();
        result.put("isBinded", isBinded);
        return Result.success(result);
    }
}
