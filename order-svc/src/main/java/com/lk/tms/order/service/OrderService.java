package com.lk.tms.order.service;

import com.lk.tms.order.entity.Order;
import com.lk.tms.order.pojo.dto.OrderSyncDTO;
import com.mybatisflex.core.service.IService;

public interface OrderService extends IService<Order> {
    void sync(OrderSyncDTO dto);
}

