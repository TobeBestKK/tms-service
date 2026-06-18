package com.lk.tms.order.entity;

import com.mybatisflex.annotation.Table;
import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * TMS退货单明细表 实体类。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "tms_return_order_item", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class ReturnOrderItem extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 退货单ID
     */
    private Integer returnOrderId;

    /**
     * 原始订单明细ID
     */
    private Integer returnOrderItemId;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 原始数量
     */
    private BigDecimal quantity;

    /**
     * 退货数量
     */
    private BigDecimal returnQuantity;

    /**
     * 单位
     */
    private String unit;

    /**
     * 单价
     */
    private BigDecimal unitPrice;

    /**
     * 制造商
     */
    private String manufacturer;
}
