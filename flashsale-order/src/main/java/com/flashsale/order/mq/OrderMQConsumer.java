package com.flashsale.order.mq;

import com.flashsale.common.dto.SeckillOrderDTO;
import com.flashsale.order.service.OrderService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import javax.annotation.Resource;

@Slf4j
@Component
public class OrderMQConsumer {
    @Resource
    private OrderService orderService;
    @RabbitListener(queues = "seckill.order.queue")
    public void handleSeckillOrder(SeckillOrderDTO dto) {
        log.info("接收到秒杀订单消息: {}", dto);
        try {
            orderService.createSeckillOrder(dto);
            log.info("订单处理成功");
        } catch (Exception e) {
            log.error("订单处理失败: {}", e.getMessage(), e);
        }
    }
}
