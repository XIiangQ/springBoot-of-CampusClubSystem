package cn.edu.cdcas.controller;

import cn.edu.cdcas.OpLog;
import cn.edu.cdcas.common.Result;
import cn.edu.cdcas.entity.User;
import cn.edu.cdcas.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    @Autowired private UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestBody User req, HttpSession session) {
        User user = userService.login(req.getUsername(), req.getPassword());
        user.setPassword(null);
        session.setAttribute("loginUser", user);
        return Result.ok(user);
    }

    @PostMapping("/register")
    @OpLog("用户注册")
    public Result<Void> register(@RequestBody User user) {
        userService.register(user);
        return Result.ok();
    }

    @GetMapping("/logout")
    @OpLog("用户退出登录")
    public Result<Void> logout(HttpSession session) {
        session.invalidate();
        return Result.ok();
    }

    @GetMapping("/me")
    public Result<User> me(HttpSession session) {
        return Result.ok((User) session.getAttribute("loginUser"));
    }
}