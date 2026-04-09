package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("countdown")
public class Countdown {
    @TableId
    private Long id;
    private Long coupleId;
    private String name;
    private LocalDate targetDate;
    private String bgImage;
    private Integer isExpired;
    private String createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
