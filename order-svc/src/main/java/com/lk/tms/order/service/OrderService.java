package com.lk.tms.order.service;

import com.lk.tms.order.entity.Order;
import com.lk.tms.order.pojo.dto.OrderPageDTO;
import com.lk.tms.order.pojo.dto.OrderSyncDTO;
import com.lk.tms.order.pojo.vo.OrderDetailVO;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.service.IService;

public interface OrderService extends IService<Order> {
    void sync(OrderSyncDTO dto);

    Page<OrderDetailVO> page(OrderPageDTO dto);

    OrderDetailVO detail(Integer id);

    void delete(Integer id);

    /**
     * 更新订单状态。
     *
     * @param id     订单ID
     * @param status 新状态
     */
    void updateStatus(Integer id, String status);
}

