package com.lk.tms.order.service.impl;

import com.lk.tms.order.converter.OrderConverter;
import com.lk.tms.order.converter.OrderItemConverter;
import com.lk.tms.order.entity.Order;
import com.lk.tms.order.entity.OrderItem;
import com.lk.tms.order.mapper.OrderMapper;
import com.lk.tms.order.pojo.dto.OrderSyncDTO;
import com.lk.tms.order.service.OrderItemService;
import com.lk.tms.order.service.OrderService;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {
    private final OrderItemService orderItemService;

    public OrderServiceImpl(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @Override
    @Transactional
    public void sync(OrderSyncDTO dto) {
        Order order = OrderConverter.INSTANCE.fromSyncDTO(dto);
        save(order);
        List<OrderItem> list = OrderItemConverter.INSTANCE.fromSyncDTOs(dto.getItems());
        orderItemService.saveBatch(list);
    }
}

