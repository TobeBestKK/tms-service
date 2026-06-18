package com.lk.tms.order.service.client;

import com.lk.tms.order.client.OrderClient;
import com.lk.tms.order.entity.Order;
import com.lk.tms.order.service.OrderService;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.dubbo.config.annotation.DubboService;

/**
 * 订单客户端实现，提供订单相关的 Dubbo 服务。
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

    @Override
    public OrderBasicInfo getOrderBasicInfo(Integer orderId) {
        if (orderId == null) {
            throw new IllegalArgumentException("orderId must not be null");
        }
        Order order = orderService.getById(orderId);
        if (order == null || Boolean.TRUE.equals(order.getIsDelete())) {
            return null;
        }

        OrderBasicInfo info = new OrderBasicInfo();
        info.setId(order.getId());
        info.setOrderCode(order.getOrderCode());
        info.setCustomer(order.getCustomer());
        info.setOrderStatus(order.getOrderStatus());
        info.setCarrierCompany(order.getCarrierCompany());
        info.setDeliveryDate(order.getDeliveryDate());
        info.setDeliveryProvince(order.getDeliveryProvince());
        info.setDeliveryCity(order.getDeliveryCity());
        info.setDeliveryDistrict(order.getDeliveryDistrict());
        info.setDeliveryAddress(order.getDeliveryAddress());
        return info;
    }
}