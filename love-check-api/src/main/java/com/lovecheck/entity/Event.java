package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("event")
public class Event {
    @TableId
    private Long id;
    private String userId;
    private Long coupleId;
    private String title;
    private LocalDate eventDate;
    private String category;
    private String description;
    private String images;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
