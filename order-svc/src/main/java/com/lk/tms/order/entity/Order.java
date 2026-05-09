package com.lk.tms.order.entity;

import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import com.mybatisflex.annotation.Table;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * @Author: LK
 * @Package: com.lk.tms.order.entity
 * @Project: tms
 * @ClassName: Order
 * @Date: 2026/4/3 14:55
 * @FileEffect: 实体类
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "tms_order", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class Order extends BaseModel implements Serializable {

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
     * 客户名称
     */
    private String customer;

    /**
     * 订单日期
     */
    private LocalDate orderDate;

    /**
     * 订单状态
     */
    private String orderStatus;

    /**
     * 承运公司
     */
    private String carrierCompany;

    /**
     * 发货日期
     */
    private LocalDate deliveryDate;

    /**
     * 仓库编码
     */
    private String warehouseCode;

    /**
     * 收货省份
     */
    private String deliveryProvince;

    /**
     * 收货城市
     */
    private String deliveryCity;

    /**
     * 收货区/县（字段名保持原样）
     */
    private String deliveryDistrict;

    /**
     * 收货详细地址（字段名保持原样）
     */
    private String deliveryAddress;

    /**
     * 收货联系电话
     */
    private String deliveryTel;

    /**
     * 数量
     */
    private Integer quantity;

}

