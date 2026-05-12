package com.lk.tms.order.service;

import com.lk.tms.order.entity.OrderItem;
import com.mybatisflex.core.service.IService;

import java.util.List;

/**
 * @Author: LK
 * @Package: com.lk.tms.order.service
 * @Project: tms
 * @ClassName: OrderItemService
 * @Date: 2026/4/3 15:03
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

public interface OrderItemService extends IService<OrderItem> {

    List<OrderItem> listByOrderCode(String orderCode);
}
