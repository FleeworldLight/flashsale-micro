package com.flashsale.order.controller;

import com.flashsale.common.dto.Result;
import com.flashsale.common.entity.Orders;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/order")
public class OrderController {
    private static final Map<Long, Orders> orderMap = new ConcurrentHashMap<>();
    private static long idCounter = 1;
    @GetMapping("/list")
    public Result<List<Orders>> list(@RequestHeader("userId") Long userId) {
        List<Orders> list = new ArrayList<>();
        for (Orders o : orderMap.values()) {
            if (o.getUserId().equals(userId)) list.add(o);
        }
        return Result.success(list);
    }
    @PostMapping("/create")
    public Result<Orders> create(@RequestBody Orders order) {
        order.setId(idCounter++);
        order.setOrderNo("ORD" + System.currentTimeMillis());
        order.setCreateTime(new Date());
        order.setStatus(0);
        orderMap.put(order.getId(), order);
        return Result.success(order);
    }
    @GetMapping("/{id}")
    public Result<Orders> getById(@PathVariable Long id) {
        Orders o = orderMap.get(id);
        if (o == null) return Result.error("订单不存在");
        return Result.success(o);
    }
}
