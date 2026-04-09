package com.lovecheck.common.handler;

import com.lovecheck.common.exception.BusinessException;
import com.lovecheck.common.result.Result;
import io.jsonwebtoken.JwtException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result<?> handleException(Exception e) {
        return Result.error(5001, "系统错误：" + e.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> handleValidationException(MethodArgumentNotValidException e) {
        return Result.error(3002, "参数错误：" + e.getBindingResult().getFieldError().getDefaultMessage());
    }

    @ExceptionHandler(JwtException.class)
    public Result<?> handleJwtException(JwtException e) {
        return Result.error(1001, "未登录或 Token 无效");
    }

    @ExceptionHandler(BusinessException.class)
    public Result<?> handleBusinessException(BusinessException e) {
        return Result.error(e.getCode(), e.getMessage());
    }
}
