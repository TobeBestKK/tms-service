package com.lk.tms.order.service.client;

import com.lk.tms.order.client.OrderClient;
import com.lk.tms.order.entity.Order;
import com.lk.tms.order.service.OrderService;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * @author lk
 * @since 2026-05-14
 */
@DubboService
public class OrderClientImpl implements OrderClient {
    private final OrderService orderService;

    public OrderClientImpl(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    @GlobalTransactional
    public void updateOrderStatus(Integer orderId, String status) {
        if (orderId == null || status == null || status.isBlank()) {
            throw new IllegalArgumentException("orderId and status must not be null or blank");
        }
        Order order = new Order();
        order.setId(orderId);
        order.setOrderStatus(status);
        orderService.updateById(order);
    }
}