package com.lk.tms.order.client;

/**
 * @author lk
 * @since 2026-05-14
 */
public interface OrderClient {
    void updateOrderStatus(Integer orderId, String status);
}