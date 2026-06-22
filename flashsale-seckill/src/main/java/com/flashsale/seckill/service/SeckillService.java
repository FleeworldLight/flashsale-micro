package com.flashsale.seckill.service;

import com.flashsale.common.dto.SeckillOrderDTO;
import com.flashsale.common.entity.Orders;
import com.flashsale.common.entity.Seckill;
import com.flashsale.seckill.mq.SeckillMQProducer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class SeckillService {
    @Resource
    private SeckillMQProducer seckillMQProducer;
    private static final Map<Long, Integer> stockMap = new ConcurrentHashMap<>();
    static {
        stockMap.put(1L, 10);
        stockMap.put(2L, 5);
    }
    public int getStock(Long seckillId) {
        return stockMap.getOrDefault(seckillId, 0);
    }

    public Orders processSeckill(Long userId, Seckill seckill) {
        synchronized (this) {
            Integer stock = stockMap.get(seckill.getId());
            if (stock == null || stock <= 0) return null;
            stockMap.put(seckill.getId(), stock - 1);
        }
        SeckillOrderDTO dto = new SeckillOrderDTO();
        dto.setUserId(userId);
        dto.setSeckillId(seckill.getId());
        dto.setProductId(seckill.getProductId());
        dto.setPrice(seckill.getSeckillPrice());
        dto.setQuantity(1);
        seckillMQProducer.sendSeckillOrder(dto);
        log.info("秒杀请求已发送到消息队列: userId={}, seckillId={}", userId, seckill.getId());
        Orders pending = new Orders();
        pending.setOrderNo("PENDING");
        pending.setStatus(0);
        return pending;
    }
}
