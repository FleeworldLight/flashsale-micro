package com.flashsale.order.service;

import com.flashsale.common.dto.SeckillOrderDTO;
import com.flashsale.common.entity.Orders;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.Date;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Slf4j
@Service
public class OrderService {
    private static final Map<Long, Orders> orderMap = new ConcurrentHashMap<>();
    private static long idCounter = 1;
    public Orders createSeckillOrder(SeckillOrderDTO dto) {
        Orders order = new Orders();
        order.setId(idCounter++);
        order.setOrderNo("ORD" + System.currentTimeMillis());
        order.setUserId(dto.getUserId());
        order.setProductId(dto.getProductId());
        order.setSeckillId(dto.getSeckillId());
        order.setPrice(dto.getPrice());
        order.setQuantity(dto.getQuantity());
        order.setStatus(1);
        order.setCreateTime(new Date());
        orderMap.put(order.getId(), order);
        log.info("秒杀订单创建成功: orderNo={}, userId={}, productId={}", order.getOrderNo(), dto.getUserId(), dto.getProductId());
        return order;
    }
}
