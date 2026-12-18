package cn.edu.cdcas.controller;

import cn.edu.cdcas.common.Result;
import cn.edu.cdcas.entity.SysLog;
import cn.edu.cdcas.service.SysLogService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/log")
public class LogController {
    @Autowired private SysLogService sysLogService;

    @GetMapping("/page")
    public Result<Page<SysLog>> page(@RequestParam(defaultValue="1") int page,
                                     @RequestParam(defaultValue="10") int size) {
        return Result.ok(sysLogService.page(new Page<>(page, size),
                new LambdaQueryWrapper<SysLog>().orderByDesc(SysLog::getId)));
    }
}