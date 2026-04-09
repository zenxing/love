package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("anniversary")
public class Anniversary {
    @TableId
    private Long id;
    private Long coupleId;
    private String name;
    private LocalDate date;
    private Integer isLunar;
    private String category;
    private Integer isRepeat;
    private Integer remindDays;
    private String createdBy;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
