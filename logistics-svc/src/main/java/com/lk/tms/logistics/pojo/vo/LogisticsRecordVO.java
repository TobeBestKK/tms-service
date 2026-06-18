package com.lk.tms.logistics.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 物流记录视图对象。
 */
@Data
@Schema(name = "LogisticsRecordVO", description = "物流记录视图对象")
public class LogisticsRecordVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260618L;

    @Schema(description = "主键ID")
    private Integer id;

    @Schema(description = "订单ID")
    private Integer orderId;

    @Schema(description = "操作人用户名")
    private String operatorUsername;

    @Schema(description = "操作人姓名")
    private String operatorName;

    @Schema(description = "角色名称")
    private String roleName;

    @Schema(description = "操作类型")
    private Integer operationType;

    @Schema(description = "操作类型名称")
    private String operationTypeName;

    @Schema(description = "省")
    private String province;

    @Schema(description = "市")
    private String city;

    @Schema(description = "区/县")
    private String district;

    @Schema(description = "详细地址")
    private String address;

    @Schema(description = "创建时间")
    private LocalDateTime createTime;
}
