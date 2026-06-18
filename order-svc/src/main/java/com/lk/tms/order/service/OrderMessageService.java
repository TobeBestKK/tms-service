package com.lk.tms.order.service;

import com.lk.tms.common.mq.MqConstants;
import com.lk.tms.order.pojo.dto.OrderSyncNotifyMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

/**
 * 订单消息服务，负责发送订单相关消息到 RabbitMQ。
 */
@Slf4j
@Service
public class OrderMessageService {

    private final RabbitTemplate rabbitTemplate;

    public OrderMessageService(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * 发送订单同步通知消息。
     *
     * @param message 订单同步通知消息
     */
    public void sendOrderSyncNotify(OrderSyncNotifyMessage message) {
        rabbitTemplate.convertAndSend(
                MqConstants.ORDER_EXCHANGE,
                MqConstants.ORDER_SYNC_ROUTING_KEY,
                message
        );
        log.info("发送订单同步通知消息，订单编码：{}", message.getOrderCode());
    }
}
