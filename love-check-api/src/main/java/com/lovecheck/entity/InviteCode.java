package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("invite_code")
public class InviteCode {
    @TableId
    private Long id;
    private String code;
    private String inviterId;
    private Integer status;
    private LocalDateTime expireAt;
    private String usedBy;
    private LocalDateTime createdAt;
}
