package com.lk.tms.order.service.impl;

import com.lk.tms.order.converter.OrderConverter;
import com.lk.tms.order.converter.OrderItemConverter;
import com.lk.tms.order.entity.Order;
import com.lk.tms.order.entity.OrderItem;
import com.lk.tms.order.mapper.OrderMapper;
import com.lk.tms.order.pojo.dto.OrderPageDTO;
import com.lk.tms.order.pojo.dto.OrderSyncDTO;
import com.lk.tms.order.pojo.dto.OrderSyncNotifyMessage;
import com.lk.tms.order.pojo.vo.OrderDetailVO;
import com.lk.tms.order.service.OrderItemService;
import com.lk.tms.order.service.OrderMessageService;
import com.lk.tms.order.service.OrderService;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;

@Service
public class OrderServiceImpl extends ServiceImpl<OrderMapper, Order> implements OrderService {
    private final OrderItemService orderItemService;
    private final OrderMessageService orderMessageService;

    public OrderServiceImpl(OrderItemService orderItemService, OrderMessageService orderMessageService) {
        this.orderItemService = orderItemService;
        this.orderMessageService = orderMessageService;
    }

    @Override
    @Transactional
    public void sync(OrderSyncDTO dto) {
        Order order = OrderConverter.INSTANCE.fromSyncDTO(dto);
        save(order);
        List<OrderItem> list = OrderItemConverter.INSTANCE.fromSyncDTOs(dto.getItems());
        orderItemService.saveBatch(list);

        // 订单同步成功后，发送消息通知其他服务
        OrderSyncNotifyMessage message = OrderSyncNotifyMessage.builder()
                .orderId(order.getId())
                .orderCode(order.getOrderCode())
                .orderStatus(order.getOrderStatus())
                .build();
        orderMessageService.sendOrderSyncNotify(message);
    }

    @Override
    public Page<OrderDetailVO> page(OrderPageDTO dto) {
        int pageNumber = dto == null ? 1 : dto.getPageNumber();
        int pageSize = dto == null ? 10 : dto.getPageSize();
        if (pageNumber <= 0) {
            pageNumber = 1;
        }
        if (pageSize <= 0) {
            pageSize = 10;
        } else if (pageSize > 200) {
            pageSize = 200;
        }

        QueryWrapper wrapper = QueryWrapper.create()
                .where("is_delete = ?", Boolean.FALSE);

        if (dto != null) {
            if (StringUtils.hasText(dto.getOrderCode())) {
                wrapper.and("order_code like ?", "%" + dto.getOrderCode().trim() + "%");
            }
            if (StringUtils.hasText(dto.getCustomer())) {
                wrapper.and("customer like ?", "%" + dto.getCustomer().trim() + "%");
            }
            if (StringUtils.hasText(dto.getOrderStatus())) {
                wrapper.and("order_status = ?", dto.getOrderStatus().trim());
            }
        }

        wrapper.orderBy("id desc");

        return pageAs(Page.of(pageNumber, pageSize), wrapper, OrderDetailVO.class);
    }

    @Override
    public OrderDetailVO detail(Integer id) {
        Objects.requireNonNull(id, "订单ID不能为空");
        Order order = getById(id);
        if (order == null || Boolean.TRUE.equals(order.getIsDelete())) {
            throw new IllegalArgumentException("订单不存在");
        }

        OrderDetailVO vo = new OrderDetailVO();
        vo.setId(order.getId());
        vo.setErpId(order.getErpId());
        vo.setOrderCode(order.getOrderCode());
        vo.setCustomer(order.getCustomer());
        vo.setOrderDate(order.getOrderDate());
        vo.setOrderStatus(order.getOrderStatus());
        vo.setCarrierCompany(order.getCarrierCompany());
        vo.setDeliveryDate(order.getDeliveryDate());
        vo.setWarehouseCode(order.getWarehouseCode());
        vo.setDeliveryProvince(order.getDeliveryProvince());
        vo.setDeliveryCity(order.getDeliveryCity());
        vo.setDeliveryDistrict(order.getDeliveryDistrict());
        vo.setDeliveryAddress(order.getDeliveryAddress());
        vo.setDeliveryTel(order.getDeliveryTel());
        vo.setQuantity(order.getQuantity());

        List<OrderItem> items = orderItemService.listByOrderCode(order.getOrderCode());
        List<OrderDetailVO.OrderItemVO> itemVOs = items.stream().map(item -> {
            OrderDetailVO.OrderItemVO itemVO = new OrderDetailVO.OrderItemVO();
            itemVO.setId(item.getId());
            itemVO.setErpId(item.getErpId());
            itemVO.setOrderCode(item.getOrderCode());
            itemVO.setMaterialCode(item.getMaterialCode());
            itemVO.setMaterialName(item.getMaterialName());
            itemVO.setQuantity(item.getQuantity());
            itemVO.setUnit(item.getUnit());
            itemVO.setUnitPrice(item.getUnitPrice());
            itemVO.setManufacturer(item.getManufacturer());
            return itemVO;
        }).toList();
        vo.setItems(itemVOs);

        return vo;
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        Objects.requireNonNull(id, "订单ID不能为空");
        Order order = getById(id);
        if (order == null || Boolean.TRUE.equals(order.getIsDelete())) {
            throw new IllegalArgumentException("订单不存在");
        }

        removeById(id);

        List<OrderItem> items = orderItemService.listByOrderCode(order.getOrderCode());
        if (!items.isEmpty()) {
            List<Integer> itemIds = items.stream().map(OrderItem::getId).toList();
            orderItemService.removeByIds(itemIds);
        }
    }

    @Override
    @Transactional
    public void updateStatus(Integer id, String status) {
        Objects.requireNonNull(id, "订单ID不能为空");
        Objects.requireNonNull(status, "订单状态不能为空");

        Order order = getById(id);
        if (order == null || Boolean.TRUE.equals(order.getIsDelete())) {
            throw new IllegalArgumentException("订单不存在");
        }

        // 状态流转校验
        String currentStatus = order.getOrderStatus();
        if (!isValidTransition(currentStatus, status)) {
            throw new IllegalArgumentException("不允许从[" + currentStatus + "]变更为[" + status + "]");
        }

        Order update = new Order();
        update.setId(id);
        update.setOrderStatus(status);
        updateById(update);
    }

    /**
     * 校验订单状态流转是否合法。
     * 合法流转：已确认 → 已发货 → 运输中 → 已签收
     */
    private boolean isValidTransition(String current, String next) {
        if (current == null || current.isBlank()) {
            return "已确认".equals(next);
        }
        return switch (current) {
            case "已确认" -> "已发货".equals(next);
            case "已发货" -> "运输中".equals(next);
            case "运输中" -> "已签收".equals(next);
            default -> false;
        };
    }
}

