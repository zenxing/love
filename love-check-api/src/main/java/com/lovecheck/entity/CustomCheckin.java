package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("custom_checkin")
public class CustomCheckin {
    @TableId
    private Long id;
    private String userId;
    private Long coupleId;
    private String itemName;
    private String frequency;
    private String customDays;
    private String reminderTime;
    private String icon;
    private Integer sortOrder;
    private Integer status;
    private LocalDateTime createdAt;
}
