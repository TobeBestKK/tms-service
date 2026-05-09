package com.lk.tms.order.converter;

import com.lk.tms.order.entity.OrderItem;
import com.lk.tms.order.pojo.dto.OrderSyncItemDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

/**
 * @Author: LK
 * @Package: com.lk.tms.order.converter
 * @Project: tms
 * @ClassName: OrderItemConverter
 * @Date: 2026/4/3 15:28
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

@Mapper
public interface OrderItemConverter {
    OrderItemConverter INSTANCE = Mappers.getMapper(OrderItemConverter.class);

    OrderItem fromSyncDTO(OrderSyncItemDTO dto);

    List<OrderItem> fromSyncDTOs(List<OrderSyncItemDTO> items);
}
