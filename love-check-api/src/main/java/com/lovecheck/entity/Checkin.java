package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("checkin")
public class Checkin {
    @TableId
    private Long id;
    private String userId;
    private Long coupleId;
    private LocalDate checkinDate;
    private String remark;
    private LocalDateTime createdAt;
}
