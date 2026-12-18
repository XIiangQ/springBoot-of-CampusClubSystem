package cn.edu.cdcas.service.impl;

import cn.edu.cdcas.common.BusinessException;
import cn.edu.cdcas.entity.Activity;
import cn.edu.cdcas.entity.Registration;
import cn.edu.cdcas.mapper.ActivityMapper;
import cn.edu.cdcas.mapper.RegistrationMapper;
import cn.edu.cdcas.service.RegistrationService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class RegistrationServiceImpl extends ServiceImpl<RegistrationMapper, Registration> implements RegistrationService {

    @Autowired private ActivityMapper activityMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void signUp(Long userId, Long activityId) {
        Activity activity = activityMapper.selectById(activityId);
        if (activity == null) throw new BusinessException("活动不存在");
        if ("已结束".equals(activity.getStatus())) throw new BusinessException("活动已结束，无法报名");

        Registration exist = getOne(new LambdaQueryWrapper<Registration>()
                .eq(Registration::getUserId, userId)
                .eq(Registration::getActivityId, activityId));

        if (exist != null && "已报名".equals(exist.getStatus())) {
            throw new BusinessException("您已报名该活动，请勿重复报名");
        }
        if (activity.getCurrentNum() >= activity.getMaxNum()) {
            throw new BusinessException("活动名额已满，报名失败");
        }

        if (exist != null) {
            exist.setStatus("已报名");
            exist.setRegTime(LocalDateTime.now());
            updateById(exist);
        } else {
            Registration reg = new Registration();
            reg.setUserId(userId);
            reg.setActivityId(activityId);
            reg.setRegTime(LocalDateTime.now());
            reg.setStatus("已报名");
            save(reg);
        }
        activity.setCurrentNum(activity.getCurrentNum() + 1);
        if (activity.getCurrentNum() >= activity.getMaxNum()) activity.setStatus("已满");
        activityMapper.updateById(activity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void cancel(Long userId, Long activityId) {
        Registration exist = getOne(new LambdaQueryWrapper<Registration>()
                .eq(Registration::getUserId, userId)
                .eq(Registration::getActivityId, activityId));
        if (exist == null || !"已报名".equals(exist.getStatus())) {
            throw new BusinessException("未找到有效报名记录");
        }
        exist.setStatus("已取消");
        updateById(exist);

        Activity activity = activityMapper.selectById(activityId);
        if (activity != null && activity.getCurrentNum() > 0) {
            activity.setCurrentNum(activity.getCurrentNum() - 1);
            if ("已满".equals(activity.getStatus())) activity.setStatus("报名中");
            activityMapper.updateById(activity);
        }
    }
}