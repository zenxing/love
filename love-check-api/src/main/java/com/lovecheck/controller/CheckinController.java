package com.lovecheck.controller;

import com.lovecheck.common.result.Result;
import com.lovecheck.entity.Checkin;
import com.lovecheck.service.CheckinService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/checkin")
public class CheckinController {

    private final CheckinService checkinService;

    public CheckinController(CheckinService checkinService) {
        this.checkinService = checkinService;
    }

    @PostMapping("/daily")
    public Result<?> dailyCheckin(@RequestBody Map<String, String> request, @RequestAttribute("openid") String openid) {
        String remark = request.get("remark");
        checkinService.dailyCheckin(openid, remark);

        Map<String, Object> result = new HashMap<>();
        result.put("checkinDate", LocalDate.now().toString());
        result.put("totalDays", checkinService.getTotalCheckinDays(openid));
        result.put("continuousDays", checkinService.getContinuousDays(openid));

        return Result.success(result);
    }

    @GetMapping("/daily/status")
    public Result<?> getDailyStatus(@RequestAttribute("openid") String openid) {
        boolean checked = checkinService.checkTodayStatus(openid);
        Map<String, Boolean> result = new HashMap<>();
        result.put("checked", checked);
        return Result.success(result);
    }

    @GetMapping("/history")
    public Result<?> getCheckinHistory(
            @RequestAttribute("openid") String openid,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "20") int pageSize
    ) {
        List<Checkin> checkins = checkinService.getCheckinHistory(openid, page, pageSize);
        Map<String, Object> result = new HashMap<>();
        result.put("list", checkins);
        result.put("total", checkins.size());
        result.put("page", page);
        result.put("pageSize", pageSize);
        return Result.success(result);
    }

    @GetMapping("/calendar")
    public Result<?> getCalendarData(@RequestAttribute("openid") String openid, @RequestParam String yearMonth) {
        return Result.success();
    }
}
