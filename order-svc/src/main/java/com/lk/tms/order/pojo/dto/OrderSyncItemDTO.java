package com.lk.tms.order.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Schema(name = "OrderSyncItemDTO", description = "订单同步明细参数")
public class OrderSyncItemDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260402L;

    @Schema(description = "ERP明细ID", example = "ERP-ITEM-1")
    private String erpId;

    @NotBlank(message = "物料编码不能为空")
    @Schema(description = "物料编码", example = "MAT001")
    private String materialCode;

    @Schema(description = "物料名称", example = "钢管")
    private String materialName;

    @NotNull(message = "明细数量不能为空")
    @Min(value = 0, message = "明细数量不能小于0")
    @Schema(description = "明细数量", example = "10")
    private Integer quantity;

    @Schema(description = "单位", example = "箱")
    private String unit;

    @NotNull(message = "单价不能为空")
    @DecimalMin(value = "0", inclusive = true, message = "单价不能小于0")
    @Schema(description = "单价", example = "18.50")
    private BigDecimal unitPrice;

    @Schema(description = "制造商", example = "XX制造厂")
    private String manufacturer;
}

