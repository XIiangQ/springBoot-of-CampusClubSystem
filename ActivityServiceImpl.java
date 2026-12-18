package cn.edu.cdcas.service.impl;
import cn.edu.cdcas.entity.Activity;
import cn.edu.cdcas.mapper.ActivityMapper;
import cn.edu.cdcas.service.ActivityService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements ActivityService {}