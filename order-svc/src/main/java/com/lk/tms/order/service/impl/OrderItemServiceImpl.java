package com.lk.tms.order.service.impl;

import com.lk.tms.order.entity.OrderItem;
import com.lk.tms.order.mapper.OrderItemMapper;
import com.lk.tms.order.service.OrderItemService;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * @Author: LK
 * @Package: com.lk.tms.order.service.impl
 * @Project: tms
 * @ClassName: OrderItemServiceImpl
 * @Date: 2026/4/3 15:14
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

@Service
public class OrderItemServiceImpl extends ServiceImpl<OrderItemMapper, OrderItem> implements OrderItemService {

}
