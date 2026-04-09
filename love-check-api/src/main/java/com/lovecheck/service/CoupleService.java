package com.lovecheck.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lovecheck.common.exception.BusinessException;
import com.lovecheck.entity.Couple;
import com.lovecheck.entity.InviteCode;
import com.lovecheck.entity.User;
import com.lovecheck.mapper.CoupleMapper;
import com.lovecheck.mapper.InviteCodeMapper;
import com.lovecheck.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Random;

@Service
public class CoupleService {

    private final UserMapper userMapper;
    private final CoupleMapper coupleMapper;
    private final InviteCodeMapper inviteCodeMapper;

    public CoupleService(UserMapper userMapper, CoupleMapper coupleMapper, InviteCodeMapper inviteCodeMapper) {
        this.userMapper = userMapper;
        this.coupleMapper = coupleMapper;
        this.inviteCodeMapper = inviteCodeMapper;
    }

    public String generateInviteCode(String inviterId) {
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("openid", inviterId));
        if (user.getCoupleId() != null) {
            throw new BusinessException(2003, "已绑定情侣");
        }

        String code = generateRandomCode();

        while (inviteCodeMapper.selectOne(new QueryWrapper<InviteCode>().eq("code", code)) != null) {
            code = generateRandomCode();
        }

        InviteCode inviteCode = new InviteCode();
        inviteCode.setCode(code);
        inviteCode.setInviterId(inviterId);
        inviteCode.setStatus(0);
        inviteCode.setExpireAt(LocalDateTime.now().plusHours(24));
        inviteCode.setCreatedAt(LocalDateTime.now());
        inviteCodeMapper.insert(inviteCode);

        return code;
    }

    private String generateRandomCode() {
        Random random = new Random();
        StringBuilder code = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            code.append(random.nextInt(10));
        }
        return code.toString();
    }

    public void verifyInviteCode(String code, String userId) {
        InviteCode inviteCode = inviteCodeMapper.selectOne(new QueryWrapper<InviteCode>().eq("code", code));
        if (inviteCode == null) {
            throw new BusinessException(2001, "邀请码无效");
        }

        if (inviteCode.getStatus() != 0) {
            throw new BusinessException(2001, "邀请码已使用");
        }

        if (inviteCode.getExpireAt().isBefore(LocalDateTime.now())) {
            throw new BusinessException(2002, "邀请码已过期");
        }

        String inviterId = inviteCode.getInviterId();
        if (inviterId.equals(userId)) {
            throw new BusinessException(2001, "不能使用自己的邀请码");
        }

        User inviter = userMapper.selectOne(new QueryWrapper<User>().eq("openid", inviterId));
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("openid", userId));

        if (inviter.getCoupleId() != null || user.getCoupleId() != null) {
            throw new BusinessException(2003, "已有绑定关系");
        }

        Couple couple = new Couple();
        couple.setUser1Id(inviterId);
        couple.setUser2Id(userId);
        couple.setTogetherDate(LocalDate.now());
        couple.setStatus(0);
        couple.setCreatedAt(LocalDateTime.now());
        couple.setUpdatedAt(LocalDateTime.now());
        coupleMapper.insert(couple);

        inviter.setCoupleId(couple.getId());
        inviter.setUpdatedAt(LocalDateTime.now());
        userMapper.updateById(inviter);

        user.setCoupleId(couple.getId());
        user.setUpdatedAt(LocalDateTime.now());
        userMapper.updateById(user);

        inviteCode.setStatus(1);
        inviteCode.setUsedBy(userId);
        inviteCodeMapper.updateById(inviteCode);
    }

    public void unbind(String openid) {
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("openid", openid));
        if (user.getCoupleId() == null) {
            throw new BusinessException(1002, "未绑定情侣");
        }

        Couple couple = coupleMapper.selectById(user.getCoupleId());
        if (couple == null) {
            throw new BusinessException(1002, "情侣关系不存在");
        }

        couple.setStatus(1);
        couple.setUnbindTime(LocalDateTime.now());
        couple.setUpdatedAt(LocalDateTime.now());
        coupleMapper.updateById(couple);

        User user1 = userMapper.selectOne(new QueryWrapper<User>().eq("openid", couple.getUser1Id()));
        User user2 = userMapper.selectOne(new QueryWrapper<User>().eq("openid", couple.getUser2Id()));

        if (user1 != null) {
            user1.setCoupleId(null);
            user1.setStatus(1);
            user1.setUpdatedAt(LocalDateTime.now());
            userMapper.updateById(user1);
        }

        if (user2 != null) {
            user2.setCoupleId(null);
            user2.setStatus(1);
            user2.setUpdatedAt(LocalDateTime.now());
            userMapper.updateById(user2);
        }
    }

    public boolean checkBindingStatus(String openid) {
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("openid", openid));
        return user != null && user.getCoupleId() != null;
    }
}
