package com.lk.tms.order.converter;

import com.lk.tms.order.entity.Order;
import com.lk.tms.order.pojo.dto.OrderSyncDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @Author: LK
 * @Package: com.lk.tms.order.converter
 * @Project: tms
 * @ClassName: OrderConverter
 * @Date: 2026/4/3 15:28
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */
@Mapper
public interface OrderConverter {
    OrderConverter INSTANCE = Mappers.getMapper(OrderConverter.class);

    Order fromSyncDTO(OrderSyncDTO dto);
}
