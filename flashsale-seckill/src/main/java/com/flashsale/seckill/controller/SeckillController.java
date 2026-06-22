package com.flashsale.seckill.controller;

import com.flashsale.common.dto.Result;
import com.flashsale.common.entity.Orders;
import com.flashsale.common.entity.Seckill;
import com.flashsale.common.util.JwtUtil;
import com.flashsale.seckill.service.SeckillService;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@RestController
@RequestMapping("/seckill")
public class SeckillController {
    private static final Map<Long, Seckill> seckillMap = new ConcurrentHashMap<>();
    static {
        Seckill s1 = new Seckill(); s1.setId(1L); s1.setProductId(1L);
        s1.setSeckillPrice(new BigDecimal("5999")); s1.setStock(10);
        Calendar cal = Calendar.getInstance();
        cal.set(2026, Calendar.JUNE, 21, 20, 0, 0);
        s1.setStartTime(cal.getTime());
        cal.set(2026, Calendar.JUNE, 21, 23, 0, 0);
        s1.setEndTime(cal.getTime()); s1.setStatus(1);
        Seckill s2 = new Seckill(); s2.setId(2L); s2.setProductId(2L);
        s2.setSeckillPrice(new BigDecimal("8999")); s2.setStock(5);
        cal.set(2026, Calendar.JUNE, 21, 20, 0, 0);
        s2.setStartTime(cal.getTime());
        cal.set(2026, Calendar.JUNE, 21, 23, 0, 0);
        s2.setEndTime(cal.getTime()); s2.setStatus(1);
        seckillMap.put(1L, s1); seckillMap.put(2L, s2);
    }
    @Resource
    private SeckillService seckillService;
    @GetMapping("/list")
    public Result<Collection<Seckill>> list() {
        return Result.success(seckillMap.values());
    }
    @GetMapping("/detail/{id}")
    public Result<Seckill> detail(@PathVariable Long id) {
        Seckill s = seckillMap.get(id);
        if (s == null) return Result.error("秒杀活动不存在");
        return Result.success(s);
    }
    @PostMapping("/doSeckill/{seckillId}")
    public Result<Orders> doSeckill(@RequestHeader("Authorization") String token, @PathVariable Long seckillId) {
        if (token.startsWith("Bearer ")) token = token.substring(7);
        Long userId = JwtUtil.getUserId(token);
        Seckill seckill = seckillMap.get(seckillId);
        if (seckill == null) return Result.error("秒杀活动不存在");
        if (seckillService.getStock(seckillId) <= 0) return Result.error("已售罄");
        Orders order = seckillService.processSeckill(userId, seckill);
        if (order != null) return Result.success(order);
        return Result.error("秒杀失败，库存不足");
    }
}
