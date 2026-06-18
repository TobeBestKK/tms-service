package com.lk.tms.order.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 退货单详情视图对象。
 */
@Data
@Schema(name = "ReturnOrderDetailVO", description = "退货单详情视图对象")
public class ReturnOrderDetailVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260618L;

    @Schema(description = "主键ID")
    private Integer id;

    @Schema(description = "退货单编码")
    private String returnOrderCode;

    @Schema(description = "原始订单ID")
    private Integer originalOrderId;

    @Schema(description = "原始订单编码")
    private String originalOrderCode;

    @Schema(description = "退货来源")
    private String returnSource;

    @Schema(description = "退货原因类型")
    private String returnReasonType;

    @Schema(description = "退货详细原因")
    private String returnReason;

    @Schema(description = "退货单状态")
    private String returnStatus;

    @Schema(description = "收货省份")
    private String deliveryProvince;

    @Schema(description = "收货城市")
    private String deliveryCity;

    @Schema(description = "收货区/县")
    private String deliveryDistrict;

    @Schema(description = "收货详细地址")
    private String deliveryAddress;

    @Schema(description = "退货数量")
    private BigDecimal quantity;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;

    @Schema(description = "创建人")
    private String createUser;

    @Schema(description = "退货明细列表")
    private List<ReturnOrderItemVO> items;

    /**
     * 退货单明细视图对象。
     */
    @Data
    @Schema(name = "ReturnOrderItemVO", description = "退货单明细视图对象")
    public static class ReturnOrderItemVO implements Serializable {

        @Serial
        private static final long serialVersionUID = 20260618L;

        @Schema(description = "主键ID")
        private Integer id;

        @Schema(description = "物料编码")
        private String materialCode;

        @Schema(description = "物料名称")
        private String materialName;

        @Schema(description = "原始数量")
        private BigDecimal quantity;

        @Schema(description = "退货数量")
        private BigDecimal returnQuantity;

        @Schema(description = "单位")
        private String unit;

        @Schema(description = "单价")
        private BigDecimal unitPrice;

        @Schema(description = "制造商")
        private String manufacturer;
    }
}
