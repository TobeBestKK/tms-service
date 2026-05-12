package com.lk.tms.order.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Data
@Schema(name = "OrderDetailVO", description = "订单详情视图对象")
public class OrderDetailVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260512L;

    @Schema(description = "主键ID")
    private Integer id;

    @Schema(description = "ERP系统ID")
    private String erpId;

    @Schema(description = "订单编码")
    private String orderCode;

    @Schema(description = "客户名称")
    private String customer;

    @Schema(description = "订单日期")
    private LocalDate orderDate;

    @Schema(description = "订单状态")
    private String orderStatus;

    @Schema(description = "承运公司")
    private String carrierCompany;

    @Schema(description = "发货日期")
    private LocalDate deliveryDate;

    @Schema(description = "仓库编码")
    private String warehouseCode;

    @Schema(description = "收货省份")
    private String deliveryProvince;

    @Schema(description = "收货城市")
    private String deliveryCity;

    @Schema(description = "收货区/县")
    private String deliveryDistrict;

    @Schema(description = "收货详细地址")
    private String deliveryAddress;

    @Schema(description = "收货联系电话")
    private String deliveryTel;

    @Schema(description = "数量")
    private Integer quantity;

    @Schema(description = "订单明细列表")
    private List<OrderItemVO> items;

    @Data
    @Schema(name = "OrderItemVO", description = "订单明细视图对象")
    public static class OrderItemVO implements Serializable {

        @Serial
        private static final long serialVersionUID = 20260512L;

        @Schema(description = "主键ID")
        private Integer id;

        @Schema(description = "ERP系统ID")
        private String erpId;

        @Schema(description = "订单编码")
        private String orderCode;

        @Schema(description = "物料编码")
        private String materialCode;

        @Schema(description = "物料名称")
        private String materialName;

        @Schema(description = "数量")
        private Integer quantity;

        @Schema(description = "单位")
        private String unit;

        @Schema(description = "单价")
        private BigDecimal unitPrice;

        @Schema(description = "制造商")
        private String manufacturer;
    }
}
