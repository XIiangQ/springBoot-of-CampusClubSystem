package cn.edu.cdcas.service.impl;

import cn.edu.cdcas.common.BusinessException;
import cn.edu.cdcas.entity.User;
import cn.edu.cdcas.mapper.UserMapper;
import cn.edu.cdcas.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {
    @Override
    public User login(String username, String password) {
        User user = getOne(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        if (user == null || !user.getPassword().equals(password)) {
            throw new BusinessException("账号或密码错误");
        }
        return user;
    }

    @Override
    public void register(User user) {
        long count = count(new LambdaQueryWrapper<User>().eq(User::getUsername, user.getUsername()));
        if (count > 0) throw new BusinessException("账号已存在");
        user.setRole("USER");
        save(user);
    }
}