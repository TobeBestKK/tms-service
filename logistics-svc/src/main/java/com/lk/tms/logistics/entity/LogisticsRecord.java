package com.lk.tms.logistics.entity;

import com.mybatisflex.annotation.Table;
import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import lombok.*;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * TMS物流操作记录表 实体类。
 *
 * @author lk
 * @since 2026-05-14
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "tms_logistics_record", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class LogisticsRecord extends BaseModel implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 订单ID（关联订单表）
     */
    private Integer orderId;

    /**
     * 操作人用户名
     */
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

}