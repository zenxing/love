package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("mood")
public class Mood {
    @TableId
    private Long id;
    private String userId;
    private Long coupleId;
    private String moodType;
    private String content;
    private LocalDateTime createdAt;
}
