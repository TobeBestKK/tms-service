package com.lk.tms.order.service.impl;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.lk.tms.order.entity.ReturnOrderItem;
import com.lk.tms.order.mapper.ReturnOrderItemMapper;
import com.lk.tms.order.service.ReturnOrderItemService;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * TMS退货单明细表 服务层实现。
 */
@Service
public class ReturnOrderItemServiceImpl extends ServiceImpl<ReturnOrderItemMapper, ReturnOrderItem> implements ReturnOrderItemService {

    @Override
    public List<ReturnOrderItem> listByReturnOrderId(Integer returnOrderId) {
        QueryWrapper wrapper = QueryWrapper.create()
                .where("return_order_id = ?", returnOrderId)
                .and("is_delete = ?", Boolean.FALSE);
        return list(wrapper);
    }
}
