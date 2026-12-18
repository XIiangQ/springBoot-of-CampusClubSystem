package cn.edu.cdcas.service.impl;
import cn.edu.cdcas.entity.SysLog;
import cn.edu.cdcas.mapper.SysLogMapper;
import cn.edu.cdcas.service.SysLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class SysLogServiceImpl extends ServiceImpl<SysLogMapper, SysLog> implements SysLogService {}