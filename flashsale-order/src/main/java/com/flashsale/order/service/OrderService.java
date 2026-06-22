package com.flashsale.order.service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.flashsale.common.dto.SeckillOrderDTO;
import com.flashsale.common.entity.Orders;
import com.flashsale.order.mapper.OrderMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

@Slf4j
@Service
public class OrderService {
    @Resource
    private OrderMapper orderMapper;

    public Orders createSeckillOrder(SeckillOrderDTO dto) {
        Orders order = new Orders();
        order.setOrderNo("ORD" + System.currentTimeMillis());
        order.setUserId(dto.getUserId());
        order.setProductId(dto.getProductId());
        order.setSeckillId(dto.getSeckillId());
        order.setPrice(dto.getPrice());
        order.setQuantity(dto.getQuantity());
        order.setStatus(1);
        order.setCreateTime(new Date());
        orderMapper.insert(order);
        log.info("秒杀订单创建成功: orderNo={}, userId={}, productId={}", order.getOrderNo(), dto.getUserId(), dto.getProductId());
        return order;
    }

    public List<Orders> listByUserId(Long userId) {
        LambdaQueryWrapper<Orders> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Orders::getUserId, userId);
        return orderMapper.selectList(wrapper);
    }

    public Orders getById(Long id) {
        return orderMapper.selectById(id);
    }
}
