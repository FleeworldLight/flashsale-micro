package com.flashsale.auth.controller;

import com.flashsale.common.dto.Result;
import com.flashsale.common.entity.User;
import com.flashsale.common.util.JwtUtil;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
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
    public Result<Map<String, Object>> login(@RequestBody User user) {
        User u = userMap.get(user.getUsername());
        if (u == null || !u.getPassword().equals(user.getPassword()))
            return Result.error("用户名或密码错误");
        String token = JwtUtil.generateToken(u.getId(), u.getUsername());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("userId", u.getId());
        return Result.success(data);
    }
    @PostMapping("/register")
    public Result<Map<String, Object>> register(@RequestBody User user) {
        if (userMap.containsKey(user.getUsername()))
            return Result.error("用户名已存在");
        user.setId((long)(userMap.size() + 1));
        userMap.put(user.getUsername(), user);
        String token = JwtUtil.generateToken(user.getId(), user.getUsername());
        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("userId", user.getId());
        return Result.success(data);
    }
}
