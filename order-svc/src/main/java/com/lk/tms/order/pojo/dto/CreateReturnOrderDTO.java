package com.lk.tms.order.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * 创建退货单参数。
 */
@Data
@Schema(name = "CreateReturnOrderDTO", description = "创建退货单参数")
public class CreateReturnOrderDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260618L;

    @NotNull(message = "原订单ID不能为空")
    @Schema(description = "原订单ID")
    private Integer originalOrderId;

    @Schema(description = "退货来源")
    private String returnSource;

    @Schema(description = "退货原因类型")
    private String returnReasonType;

    @Schema(description = "退货详细原因")
    private String returnReason;

    @Schema(description = "收货省份")
    private String deliveryProvince;

    @Schema(description = "收货城市")
    private String deliveryCity;

    @Schema(description = "收货区/县")
    private String deliveryDistrict;

    @Schema(description = "收货详细地址")
    private String deliveryAddress;

    @NotNull(message = "退货数量不能为空")
    @Schema(description = "退货数量")
    private BigDecimal quantity;

    @NotEmpty(message = "退货明细不能为空")
    @Valid
    @Schema(description = "退货明细")
    private List<ReturnOrderItemDTO> items;

    /**
     * 退货单明细参数。
     */
    @Data
    @Schema(name = "ReturnOrderItemDTO", description = "退货单明细参数")
    public static class ReturnOrderItemDTO implements Serializable {

        @Serial
        private static final long serialVersionUID = 20260618L;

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
