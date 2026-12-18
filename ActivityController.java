package cn.edu.cdcas.controller;

import cn.edu.cdcas.OpLog;
import cn.edu.cdcas.common.Result;
import cn.edu.cdcas.entity.Activity;
import cn.edu.cdcas.entity.Registration;
import cn.edu.cdcas.mapper.ActivityMapper;
import cn.edu.cdcas.service.ActivityService;
import cn.edu.cdcas.service.RegistrationService;
import cn.edu.cdcas.vo.ActivityVO;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/activity")
public class ActivityController {
    @Autowired private ActivityService activityService;
    @Autowired private ActivityMapper activityMapper;
    @Autowired private RegistrationService registrationService; // 新增注入

    @GetMapping("/page")
    public Result<Page<ActivityVO>> page(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "5") int size,
            String title, Long clubId, String status,
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime startTime,
            @DateTimeFormat(pattern = "yyyy-MM-dd HH:mm:ss") LocalDateTime endTime) {
        return Result.ok(activityMapper.selectActivityPage(new Page<>(page, size),
                title, clubId, status, startTime, endTime));
    }

    @GetMapping("/{id}")
    public Result<ActivityVO> detail(@PathVariable Long id) {
        return Result.ok(activityMapper.selectDetailById(id));
    }

    @PostMapping("/save")
    @OpLog("发布/修改活动")
    public Result<Void> save(@RequestBody Activity activity) {
        if (activity.getId() == null) {
            activity.setCurrentNum(0);
            if (activity.getStatus() == null) activity.setStatus("报名中");
        }
        activityService.saveOrUpdate(activity);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    @OpLog("删除活动")
    public Result<Void> delete(@PathVariable Long id) {
        // 先删除该活动关联的报名记录
        registrationService.remove(new LambdaQueryWrapper<Registration>()
                .eq(Registration::getActivityId, id));
        // 再删除活动本身
        activityService.removeById(id);
        return Result.ok();
    }

    @DeleteMapping("/batch")
    @OpLog("批量删除活动")
    public Result<Void> batchDelete(@RequestBody List<Long> ids) {
        // 先删除关联报名记录
        registrationService.remove(new LambdaQueryWrapper<Registration>()
                .in(Registration::getActivityId, ids));
        // 再批量删除活动
        activityService.removeByIds(ids);
        return Result.ok();
    }

    @PostMapping("/upload")
    @OpLog("上传活动海报")
    public Result<String> upload(@RequestParam("file") MultipartFile file) throws Exception {
        String dir = "D:/cdcas-upload/";
        File folder = new File(dir);
        if (!folder.exists()) folder.mkdirs();
        String filename = UUID.randomUUID() + "_" + file.getOriginalFilename();
        file.transferTo(new File(folder, filename));
        return Result.ok("/upload/" + filename);
    }
}