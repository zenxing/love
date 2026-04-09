package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("post")
public class Post {
    @TableId
    private Long id;
    private String userId;
    private Long coupleId;
    private String content;
    private String images;
    private Integer isDeleted;
    private LocalDateTime createdAt;
}
