package com.lk.tms.order.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 更新订单状态参数。
 */
@Data
@Schema(name = "UpdateOrderStatusDTO", description = "更新订单状态参数")
public class UpdateOrderStatusDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260618L;

    @NotBlank(message = "新状态不能为空")
    @Schema(description = "新状态", example = "已发货")
    private String newStatus;
}
