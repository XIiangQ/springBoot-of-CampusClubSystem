package cn.edu.cdcas.service.impl;
import cn.edu.cdcas.entity.Club;
import cn.edu.cdcas.mapper.ClubMapper;
import cn.edu.cdcas.service.ClubService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class ClubServiceImpl extends ServiceImpl<ClubMapper, Club> implements ClubService {}