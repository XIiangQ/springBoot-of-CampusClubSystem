package cn.edu.cdcas.service;
import cn.edu.cdcas.entity.Registration;
import com.baomidou.mybatisplus.extension.service.IService;

public interface RegistrationService extends IService<Registration> {
    void signUp(Long userId, Long activityId);
    void cancel(Long userId, Long activityId);
}