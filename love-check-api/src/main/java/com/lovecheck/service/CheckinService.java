package com.lovecheck.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.lovecheck.common.exception.BusinessException;
import com.lovecheck.entity.Checkin;
import com.lovecheck.entity.User;
import com.lovecheck.mapper.CheckinMapper;
import com.lovecheck.mapper.UserMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class CheckinService {

    private final UserMapper userMapper;
    private final CheckinMapper checkinMapper;

    public CheckinService(UserMapper userMapper, CheckinMapper checkinMapper) {
        this.userMapper = userMapper;
        this.checkinMapper = checkinMapper;
    }

    public void dailyCheckin(String openid, String remark) {
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("openid", openid));
        if (user.getCoupleId() == null) {
            throw new BusinessException(1002, "未绑定情侣");
        }

        LocalDate today = LocalDate.now();
        Checkin existingCheckin = checkinMapper.selectOne(
                new QueryWrapper<Checkin>()
                        .eq("user_id", openid)
                        .eq("checkin_date", today)
        );

        if (existingCheckin != null) {
            throw new BusinessException(3001, "今日已打卡");
        }

        Checkin checkin = new Checkin();
        checkin.setUserId(openid);
        checkin.setCoupleId(user.getCoupleId());
        checkin.setCheckinDate(today);
        checkin.setRemark(remark);
        checkin.setCreatedAt(LocalDateTime.now());
        checkinMapper.insert(checkin);
    }

    public boolean checkTodayStatus(String openid) {
        LocalDate today = LocalDate.now();
        Checkin checkin = checkinMapper.selectOne(
                new QueryWrapper<Checkin>()
                        .eq("user_id", openid)
                        .eq("checkin_date", today)
        );
        return checkin != null;
    }

    public List<Checkin> getCheckinHistory(String openid, int page, int pageSize) {
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("openid", openid));
        if (user.getCoupleId() == null) {
            throw new BusinessException(1002, "未绑定情侣");
        }

        return checkinMapper.selectList(
                new QueryWrapper<Checkin>()
                        .eq("couple_id", user.getCoupleId())
                        .orderByDesc("checkin_date")
                        .last("LIMIT " + (page - 1) * pageSize + ", " + pageSize)
        );
    }

    public int getTotalCheckinDays(String openid) {
        User user = userMapper.selectOne(new QueryWrapper<User>().eq("openid", openid));
        if (user.getCoupleId() == null) {
            throw new BusinessException(1002, "未绑定情侣");
        }

        return checkinMapper.selectCount(
                new QueryWrapper<Checkin>()
                        .eq("user_id", openid)
        );
    }

    public int getContinuousDays(String openid) {
        LocalDate today = LocalDate.now();
        int continuousDays = 0;

        while (true) {
            Checkin checkin = checkinMapper.selectOne(
                    new QueryWrapper<Checkin>()
                            .eq("user_id", openid)
                            .eq("checkin_date", today)
            );
            if (checkin == null) {
                break;
            }
            continuousDays++;
            today = today.minusDays(1);
        }

        return continuousDays;
    }
}
