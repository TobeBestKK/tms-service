package com.lk.tms.order.entity;

import com.mybatisflex.annotation.Table;
import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * TMS退货单表 实体类。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "tms_return_order", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class ReturnOrder extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 退货单编码
     */
    private String returnOrderCode;

    /**
     * 原始订单ID
     */
    private Long originalOrderId;

    /**
     * 原始订单编码
     */
    private String originalOrderCode;

    /**
     * 退货来源
     */
    private String returnSource;

    /**
     * 退货原因类型
     */
    private String returnReasonType;

    /**
     * 退货详细原因
     */
    private String returnReason;

    /**
     * 退货单状态
     */
    private String returnStatus;

    /**
     * 收货省份
     */
    private String deliveryProvince;

    /**
     * 收货城市
     */
    private String deliveryCity;

    /**
     * 收货区/县
     */
    private String deliveryDistrict;

    /**
     * 收货详细地址
     */
    private String deliveryAddress;

    /**
     * 退货数量
     */
    private BigDecimal quantity;
}
