package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("custom_checkin_log")
public class CustomCheckinLog {
    @TableId
    private Long id;
    private String userId;
    private Long itemId;
    private LocalDate logDate;
    private LocalDateTime createdAt;
}
