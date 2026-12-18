package cn.edu.cdcas.service;
import cn.edu.cdcas.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

public interface UserService extends IService<User> {
    User login(String username, String password);
    void register(User user);
}