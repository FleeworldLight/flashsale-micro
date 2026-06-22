package com.flashsale.order.controller;

import com.flashsale.common.dto.Result;
import com.flashsale.common.entity.Orders;
import com.flashsale.order.service.OrderService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Resource
    private OrderService orderService;

    @GetMapping("/list")
    public Result<List<Orders>> list(@RequestHeader("userId") Long userId) {
        return Result.success(orderService.listByUserId(userId));
    }

    @PostMapping("/create")
    public Result<Orders> create(@RequestBody Orders order) {
        return Result.error("请通过秒杀流程创建订单");
    }

    @GetMapping("/{id}")
    public Result<Orders> getById(@PathVariable Long id) {
        Orders o = orderService.getById(id);
        if (o == null) return Result.error("订单不存在");
        return Result.success(o);
    }
}
