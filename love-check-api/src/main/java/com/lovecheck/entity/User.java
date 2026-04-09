package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("user")
public class User {
    @TableId
    private Long id;
    private String openid;
    private String nickName;
    private String avatarUrl;
    private Integer gender;
    private Long coupleId;
    private Integer status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
