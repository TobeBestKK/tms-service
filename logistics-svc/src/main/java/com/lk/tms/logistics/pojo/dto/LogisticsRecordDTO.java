package com.lk.tms.logistics.pojo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @author lk
 * @since 2026-05-14
 */
@Data
public class LogisticsRecordDTO implements Serializable {
    /**
     * 订单ID（关联订单表）
     */
    @NotNull(message = "订单ID不能为空")
    private Integer orderId;

    /**
     * 操作人用户名
     */
    @NotBlank(message = "操作人用户名不能为空")
    private String operatorUsername;

    /**
     * 操作人姓名
     */
    private String operatorName;

    /**
     * 角色ID
     */
    private Long roleId;

    /**
     * 角色名称
     */
    private String roleName;

    /**
     * 操作类型
     */
    private Integer operationType;

    /**
     * 操作类型名称
     */
    private String operationTypeName;

    /**
     * 经度（单位：度）
     */
    private BigDecimal longitude;

    /**
     * 纬度（单位：度）
     */
    private BigDecimal latitude;

    /**
     * 省
     */
    private String province;

    /**
     * 市
     */
    private String city;

    /**
     * 区/县
     */
    private String district;

    /**
     * 详细地址
     */
    private String address;

    private List<Integer> fileIds;
}