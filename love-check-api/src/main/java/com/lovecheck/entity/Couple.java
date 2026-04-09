package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("couple")
public class Couple {
    @TableId
    private Long id;
    private String user1Id;
    private String user2Id;
    private LocalDate togetherDate;
    private Integer status;
    private LocalDateTime unbindTime;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
