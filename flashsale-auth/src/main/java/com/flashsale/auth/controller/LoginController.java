package com.flashsale.auth.controller;

import com.flashsale.common.dto.Result;
import com.flashsale.common.entity.User;
import com.flashsale.common.util.JwtUtil;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/user")
public class LoginController {
    private static final Map<String, User> userMap = new ConcurrentHashMap<>();
    static {
        User admin = new User();
        admin.setId(1L); admin.setUsername("admin");
        admin.setPassword("123456"); admin.setPhone("13800138000");
        userMap.put("admin", admin);
    }
    @PostMapping("/login")
    public Result<String> login(@RequestBody User user) {
        User u = userMap.get(user.getUsername());
        if (u == null || !u.getPassword().equals(user.getPassword()))
            return Result.error("用户名或密码错误");
        String token = JwtUtil.generateToken(u.getId(), u.getUsername());
        return Result.success(token);
    }
    @PostMapping("/register")
    public Result<String> register(@RequestBody User user) {
        if (userMap.containsKey(user.getUsername()))
            return Result.error("用户名已存在");
        user.setId((long)(userMap.size() + 1));
        userMap.put(user.getUsername(), user);
        return Result.success("注册成功");
    }
}
