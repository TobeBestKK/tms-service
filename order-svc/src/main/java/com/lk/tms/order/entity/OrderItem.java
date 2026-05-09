package com.lk.tms.order.entity;

import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import com.mybatisflex.annotation.Table;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * @Author: LK
 * @Package: com.lk.tms.order.entity
 * @Project: tms
 * @ClassName: OrderItem
 * @Date: 2026/4/3 14:59
 * @FileEffect: 实体类
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "tms_order_item", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class OrderItem extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * ERP系统ID
     */
    private String erpId;

    /**
     * 订单编码
     */
    private String orderCode;

    /**
     * 物料编码
     */
    private String materialCode;

    /**
     * 物料名称
     */
    private String materialName;

    /**
     * 数量
     */
    private Integer quantity;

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

