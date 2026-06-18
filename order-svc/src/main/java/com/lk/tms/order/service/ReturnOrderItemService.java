package com.lk.tms.order.service;

import com.mybatisflex.core.service.IService;
import com.lk.tms.order.entity.ReturnOrderItem;

import java.util.List;

/**
 * TMS退货单明细表 服务层。
 */
public interface ReturnOrderItemService extends IService<ReturnOrderItem> {

    /**
     * 根据退货单ID查询明细列表。
     *
     * @param returnOrderId 退货单ID
     * @return 明细列表
     */
    List<ReturnOrderItem> listByReturnOrderId(Integer returnOrderId);
}
