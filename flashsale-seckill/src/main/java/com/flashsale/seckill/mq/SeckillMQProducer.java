package com.flashsale.seckill.mq;

import com.flashsale.common.dto.SeckillOrderDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import javax.annotation.Resource;

@Slf4j
@Component
public class SeckillMQProducer {
    @Resource
    private RabbitTemplate rabbitTemplate;
    public void sendSeckillOrder(SeckillOrderDTO dto) {
        log.info("发送秒杀订单消息到队列: {}", dto);
        rabbitTemplate.convertAndSend("seckill.exchange", "seckill.order", dto);
    }
}
