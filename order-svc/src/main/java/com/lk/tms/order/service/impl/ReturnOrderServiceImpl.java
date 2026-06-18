package com.lk.tms.order.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.lk.tms.order.entity.Order;
import com.lk.tms.order.entity.ReturnOrder;
import com.lk.tms.order.entity.ReturnOrderItem;
import com.lk.tms.order.mapper.ReturnOrderMapper;
import com.lk.tms.order.pojo.dto.CreateReturnOrderDTO;
import com.lk.tms.order.pojo.dto.OrderPageDTO;
import com.lk.tms.order.pojo.vo.ReturnOrderDetailVO;
import com.lk.tms.order.service.OrderService;
import com.lk.tms.order.service.ReturnOrderItemService;
import com.lk.tms.order.service.ReturnOrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * TMS退货单表 服务层实现。
 */
@Service
public class ReturnOrderServiceImpl extends ServiceImpl<ReturnOrderMapper, ReturnOrder> implements ReturnOrderService {

    private final OrderService orderService;
    private final ReturnOrderItemService returnOrderItemService;

    public ReturnOrderServiceImpl(OrderService orderService, ReturnOrderItemService returnOrderItemService) {
        this.orderService = orderService;
        this.returnOrderItemService = returnOrderItemService;
    }

    @Override
    @Transactional
    public void create(CreateReturnOrderDTO dto) {
        // 校验原订单存在
        Order order = orderService.getById(dto.getOriginalOrderId());
        if (order == null || Boolean.TRUE.equals(order.getIsDelete())) {
            throw new IllegalArgumentException("原订单不存在");
        }

        // 生成退货单编码
        String returnOrderCode = "RO" + System.currentTimeMillis();

        // 创建退货单
        ReturnOrder returnOrder = new ReturnOrder();
        returnOrder.setReturnOrderCode(returnOrderCode);
        returnOrder.setOriginalOrderId(Long.valueOf(dto.getOriginalOrderId()));
        returnOrder.setOriginalOrderCode(order.getOrderCode());
        returnOrder.setReturnSource(dto.getReturnSource());
        returnOrder.setReturnReasonType(dto.getReturnReasonType());
        returnOrder.setReturnReason(dto.getReturnReason());
        returnOrder.setReturnStatus("待处理");
        returnOrder.setDeliveryProvince(dto.getDeliveryProvince());
        returnOrder.setDeliveryCity(dto.getDeliveryCity());
        returnOrder.setDeliveryDistrict(dto.getDeliveryDistrict());
        returnOrder.setDeliveryAddress(dto.getDeliveryAddress());
        returnOrder.setQuantity(dto.getQuantity());
        save(returnOrder);

        // 创建退货单明细
        if (dto.getItems() != null && !dto.getItems().isEmpty()) {
            AtomicInteger index = new AtomicInteger(0);
            List<ReturnOrderItem> items = dto.getItems().stream().map(itemDTO -> {
                ReturnOrderItem item = new ReturnOrderItem();
                item.setReturnOrderId(returnOrder.getId());
                item.setMaterialCode(itemDTO.getMaterialCode());
                item.setMaterialName(itemDTO.getMaterialName());
                item.setQuantity(itemDTO.getQuantity());
                item.setReturnQuantity(itemDTO.getReturnQuantity());
                item.setUnit(itemDTO.getUnit());
                item.setUnitPrice(itemDTO.getUnitPrice());
                item.setManufacturer(itemDTO.getManufacturer());
                return item;
            }).toList();
            returnOrderItemService.saveBatch(items);
        }
    }

    @Override
    public Page<ReturnOrderDetailVO> page(OrderPageDTO dto) {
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
                wrapper.and("return_order_code like ?", "%" + dto.getOrderCode().trim() + "%");
            }
            if (StringUtils.hasText(dto.getOrderStatus())) {
                wrapper.and("return_status = ?", dto.getOrderStatus().trim());
            }
        }

        wrapper.orderBy("id desc");

        return pageAs(Page.of(pageNumber, pageSize), wrapper, ReturnOrderDetailVO.class);
    }

    @Override
    public ReturnOrderDetailVO detail(Integer id) {
        Objects.requireNonNull(id, "退货单ID不能为空");
        ReturnOrder returnOrder = getById(id);
        if (returnOrder == null || Boolean.TRUE.equals(returnOrder.getIsDelete())) {
            throw new IllegalArgumentException("退货单不存在");
        }

        ReturnOrderDetailVO vo = new ReturnOrderDetailVO();
        vo.setId(returnOrder.getId());
        vo.setReturnOrderCode(returnOrder.getReturnOrderCode());
        vo.setOriginalOrderId(returnOrder.getOriginalOrderId() != null ? returnOrder.getOriginalOrderId().intValue() : null);
        vo.setOriginalOrderCode(returnOrder.getOriginalOrderCode());
        vo.setReturnSource(returnOrder.getReturnSource());
        vo.setReturnReasonType(returnOrder.getReturnReasonType());
        vo.setReturnReason(returnOrder.getReturnReason());
        vo.setReturnStatus(returnOrder.getReturnStatus());
        vo.setDeliveryProvince(returnOrder.getDeliveryProvince());
        vo.setDeliveryCity(returnOrder.getDeliveryCity());
        vo.setDeliveryDistrict(returnOrder.getDeliveryDistrict());
        vo.setDeliveryAddress(returnOrder.getDeliveryAddress());
        vo.setQuantity(returnOrder.getQuantity());
        vo.setCreateTime(returnOrder.getCreateTime());
        vo.setCreateUser(returnOrder.getCreateUser());

        // 查询退货单明细
        List<ReturnOrderItem> items = returnOrderItemService.listByReturnOrderId(id);
        List<ReturnOrderDetailVO.ReturnOrderItemVO> itemVOs = items.stream().map(item -> {
            ReturnOrderDetailVO.ReturnOrderItemVO itemVO = new ReturnOrderDetailVO.ReturnOrderItemVO();
            itemVO.setId(item.getId());
            itemVO.setMaterialCode(item.getMaterialCode());
            itemVO.setMaterialName(item.getMaterialName());
            itemVO.setQuantity(item.getQuantity());
            itemVO.setReturnQuantity(item.getReturnQuantity());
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
    public void updateStatus(Integer id, String status) {
        Objects.requireNonNull(id, "退货单ID不能为空");
        Objects.requireNonNull(status, "退货单状态不能为空");

        ReturnOrder returnOrder = getById(id);
        if (returnOrder == null || Boolean.TRUE.equals(returnOrder.getIsDelete())) {
            throw new IllegalArgumentException("退货单不存在");
        }

        ReturnOrder update = new ReturnOrder();
        update.setId(id);
        update.setReturnStatus(status);
        updateById(update);
    }
}
