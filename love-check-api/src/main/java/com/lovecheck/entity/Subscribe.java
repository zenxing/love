package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("subscribe")
public class Subscribe {
    @TableId
    private Long id;
    private String userId;
    private String templateIds;
    private LocalDateTime updatedAt;
}
