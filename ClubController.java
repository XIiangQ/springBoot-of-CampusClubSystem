package cn.edu.cdcas.controller;

import cn.edu.cdcas.OpLog;
import cn.edu.cdcas.common.Result;
import cn.edu.cdcas.entity.Club;
import cn.edu.cdcas.service.ClubService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/club")
public class ClubController {
    @Autowired private ClubService clubService;

    @GetMapping("/page")
    public Result<Page<Club>> page(@RequestParam(defaultValue="1") int page,
                                   @RequestParam(defaultValue="10") int size,
                                   String clubName) {
        LambdaQueryWrapper<Club> qw = new LambdaQueryWrapper<>();
        if (clubName != null && !clubName.isEmpty()) qw.like(Club::getClubName, clubName);
        qw.orderByDesc(Club::getId);
        return Result.ok(clubService.page(new Page<>(page, size), qw));
    }

    @PostMapping("/save")
    @OpLog("新增/修改社团")
    public Result<Void> save(@RequestBody Club club) {
        clubService.saveOrUpdate(club);
        return Result.ok();
    }

    @DeleteMapping("/{id}")
    @OpLog("删除社团")
    public Result<Void> delete(@PathVariable Long id) {
        clubService.removeById(id);
        return Result.ok();
    }
}