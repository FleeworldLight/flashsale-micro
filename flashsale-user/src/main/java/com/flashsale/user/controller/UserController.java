package com.flashsale.user.controller;

import com.flashsale.common.dto.Result;
import com.flashsale.common.entity.User;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/user")
public class UserController {
    private static final Map<Long, User> userMap = new ConcurrentHashMap<>();
    static {
        User u = new User();
        u.setId(1L); u.setUsername("admin"); u.setPhone("13800138000");
        userMap.put(1L, u);
    }
    @GetMapping("/{id}")
    public Result<User> getUser(@PathVariable Long id) {
        User user = userMap.get(id);
        if (user == null) return Result.error("用户不存在");
        return Result.success(user);
    }
    @PutMapping("/update")
    public Result<String> updateUser(@RequestBody User user) {
        userMap.put(user.getId(), user);
        return Result.success("更新成功");
    }
}
