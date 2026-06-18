package com.lk.tms.logistics.service.mq;

import com.lk.tms.common.mq.MqConstants;
import com.lk.tms.logistics.entity.LogisticsRecord;
import com.lk.tms.logistics.service.LogisticsRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 订单同步消息消费者。
 * 监听订单同步队列，收到消息后自动创建初始物流记录。
 */
@Slf4j
@Component
public class OrderSyncConsumer {

    private final LogisticsRecordService logisticsRecordService;

    public OrderSyncConsumer(LogisticsRecordService logisticsRecordService) {
        this.logisticsRecordService = logisticsRecordService;
    }

    /**
     * 监听订单同步队列，创建"已下单"状态的物流记录。
     *
     * @param message 消息体（Map 格式，由 RabbitTemplate 默认序列化）
     */
    @RabbitListener(queues = MqConstants.ORDER_SYNC_QUEUE)
    public void onOrderSync(Map<String, Object> message) {
        Integer orderId = (Integer) message.get("orderId");
        String orderCode = (String) message.get("orderCode");
        log.info("收到订单同步消息，订单ID：{}，订单编码：{}", orderId, orderCode);

        LogisticsRecord record = new LogisticsRecord();
        record.setOrderId(orderId);
        record.setOperatorUsername("system");
        record.setOperatorName("系统");
        record.setOperationType(0);
        record.setOperationTypeName("已下单");
        logisticsRecordService.save(record);

        log.info("自动创建物流记录成功，订单ID：{}", orderId);
    }
}
