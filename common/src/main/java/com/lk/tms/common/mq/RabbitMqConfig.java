package com.lk.tms.common.mq;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * RabbitMQ 配置，声明交换机、队列和绑定关系。
 */
@Configuration
public class RabbitMqConfig {

    @Bean
    public TopicExchange orderExchange() {
        return new TopicExchange(MqConstants.ORDER_EXCHANGE);
    }

    @Bean
    public Queue orderSyncQueue() {
        return new Queue(MqConstants.ORDER_SYNC_QUEUE, true);
    }

    @Bean
    public Binding orderSyncBinding(Queue orderSyncQueue, TopicExchange orderExchange) {
        return BindingBuilder.bind(orderSyncQueue).to(orderExchange).with(MqConstants.ORDER_SYNC_ROUTING_KEY);
    }
}
