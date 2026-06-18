package com.lk.tms.logistics.pojo.dto;

import com.lk.tms.common.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

/**
 * 物流记录分页查询参数。
 */
@Data
@EqualsAndHashCode(callSuper = true)
@Schema(name = "LogisticsPageDTO", description = "物流记录分页查询参数")
public class LogisticsPageDTO extends PageQuery {

    @Serial
    private static final long serialVersionUID = 20260618L;

    @Schema(description = "订单ID")
    private Integer orderId;

    @Schema(description = "操作类型")
    private Integer operationType;

    @Schema(description = "操作人用户名")
    private String operatorUsername;
}
