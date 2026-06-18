package com.lk.tms.common.mq;

/**
 * RabbitMQ 消息常量。
 */
public class MqConstants {

    /**
     * 订单交换机
     */
    public static final String ORDER_EXCHANGE = "tms.order.exchange";

    /**
     * 订单同步队列
     */
    public static final String ORDER_SYNC_QUEUE = "tms.order.sync.queue";

    /**
     * 订单同步路由键
     */
    public static final String ORDER_SYNC_ROUTING_KEY = "order.sync";

    private MqConstants() {
    }
}
