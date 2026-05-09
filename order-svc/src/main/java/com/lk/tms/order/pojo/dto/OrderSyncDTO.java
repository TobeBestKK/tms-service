package com.lk.tms.order.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

@Data
@Schema(name = "OrderSyncDTO", description = "订单同步参数")
public class OrderSyncDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260402L;

    @Schema(description = "ERP订单ID", example = "ERP-ORDER-1")
    private String erpId;

    @NotBlank(message = "订单编码不能为空")
    @Schema(description = "订单编码", example = "SO202604020001")
    private String orderCode;

    @Schema(description = "客户名称", example = "张三公司")
    private String customer;

    @NotNull(message = "订单日期不能为空")
    @Schema(description = "订单日期", example = "2026-04-02")
    private LocalDate orderDate;

    @Schema(description = "订单状态", example = "CREATED")
    private String orderStatus;

    @Schema(description = "承运公司", example = "顺丰")
    private String carrierCompany;

    @Schema(description = "发货日期", example = "2026-04-03")
    private LocalDate deliveryDate;

    @Schema(description = "仓库编码", example = "WH001")
    private String warehouseCode;

    @Schema(description = "收货省", example = "广东")
    private String deliveryProvince;

    @Schema(description = "收货市", example = "深圳")
    private String deliveryCity;

    @Schema(description = "收货区县", example = "南山区")
    private String deliveryDistrict;

    @Schema(description = "收货地址", example = "科技园1号")
    private String deliveryAddress;

    @Schema(description = "收货电话", example = "13800138000")
    private String deliveryTel;

    @NotNull(message = "订单总数量不能为空")
    @Schema(description = "订单总数量", example = "100")
    private Integer quantity;

    @NotEmpty(message = "订单明细不能为空")
    @Valid
    @Schema(description = "订单明细")
    private List<OrderSyncItemDTO> items;
}

