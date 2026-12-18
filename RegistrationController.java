package cn.edu.cdcas.controller;

import cn.edu.cdcas.OpLog;
import cn.edu.cdcas.common.Result;
import cn.edu.cdcas.entity.User;
import cn.edu.cdcas.mapper.RegistrationMapper;
import cn.edu.cdcas.service.RegistrationService;
import cn.edu.cdcas.vo.RegistrationVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.List;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {
    @Autowired private RegistrationService registrationService;
    @Autowired private RegistrationMapper registrationMapper;

    @PostMapping("/signUp/{activityId}")
    @OpLog("报名活动")
    public Result<Void> signUp(@PathVariable Long activityId, HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        registrationService.signUp(user.getId(), activityId);
        return Result.ok();
    }

    @PostMapping("/cancel/{activityId}")
    @OpLog("取消报名")
    public Result<Void> cancel(@PathVariable Long activityId, HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        registrationService.cancel(user.getId(), activityId);
        return Result.ok();
    }

    @GetMapping("/my")
    public Result<List<RegistrationVO>> my(HttpSession session) {
        User user = (User) session.getAttribute("loginUser");
        return Result.ok(registrationMapper.selectByUserId(user.getId()));
    }

    @GetMapping("/activity/{activityId}")
    public Result<List<RegistrationVO>> byActivity(@PathVariable Long activityId) {
        return Result.ok(registrationMapper.selectByActivityId(activityId));
    }
}