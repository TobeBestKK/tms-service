package com.lk.tms.order.pojo.dto;

import com.lk.tms.common.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

@EqualsAndHashCode(callSuper = true)
@Data
@Schema(name = "OrderPageDTO", description = "订单分页查询参数")
public class OrderPageDTO extends PageQuery {

    @Serial
    private static final long serialVersionUID = 20260512L;

    @Schema(description = "订单编码（模糊查询）")
    private String orderCode;

    @Schema(description = "客户名称（模糊查询）")
    private String customer;

    @Schema(description = "订单状态（精确查询）")
    private String orderStatus;
}
