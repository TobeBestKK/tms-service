package com.lk.tms.order.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

/**
 * 订单同步通知消息体。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderSyncNotifyMessage implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260618L;

    /**
     * 订单ID
     */
    private Integer orderId;

    /**
     * 订单编码
     */
    private String orderCode;

    /**
     * 订单状态
     */
    private String orderStatus;
}
