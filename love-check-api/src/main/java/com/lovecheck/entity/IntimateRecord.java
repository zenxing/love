package com.lovecheck.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("intimate_record")
public class IntimateRecord {
    @TableId
    private Long id;
    private Long coupleId;
    private LocalDate recordDate;
    private String type;
    private Integer rating;
    private String remark;
    private String createdBy;
    private LocalDateTime createdAt;
}
