package com.lovecheck.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.lovecheck.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
