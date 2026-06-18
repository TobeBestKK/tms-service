package com.lk.tms.order.client;

import java.io.Serial;
import java.time.LocalDate;

/**
 * 订单客户端接口，用于跨服务调用订单管理功能。
 */
public interface OrderClient {

    /**
     * 更新订单状态。
     *
     * @param orderId 订单ID
     * @param status  新状态
     */
    void updateOrderStatus(Integer orderId, String status);

    /**
     * 获取订单基本信息（用于物流追踪展示）。
     *
     * @param orderId 订单ID
     * @return 订单信息
     */
    OrderBasicInfo getOrderBasicInfo(Integer orderId);

    /**
     * 订单基本信息（轻量级VO，用于跨服务传输）。
     */
    class OrderBasicInfo implements java.io.Serializable {
        @Serial
        private static final long serialVersionUID = 20260618L;

        private Integer id;
        private String orderCode;
        private String customer;
        private String orderStatus;
        private String carrierCompany;
        private LocalDate deliveryDate;
        private String deliveryProvince;
        private String deliveryCity;
        private String deliveryDistrict;
        private String deliveryAddress;

        public Integer getId() { return id; }
        public void setId(Integer id) { this.id = id; }
        public String getOrderCode() { return orderCode; }
        public void setOrderCode(String orderCode) { this.orderCode = orderCode; }
        public String getCustomer() { return customer; }
        public void setCustomer(String customer) { this.customer = customer; }
        public String getOrderStatus() { return orderStatus; }
        public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
        public String getCarrierCompany() { return carrierCompany; }
        public void setCarrierCompany(String carrierCompany) { this.carrierCompany = carrierCompany; }
        public LocalDate getDeliveryDate() { return deliveryDate; }
        public void setDeliveryDate(LocalDate deliveryDate) { this.deliveryDate = deliveryDate; }
        public String getDeliveryProvince() { return deliveryProvince; }
        public void setDeliveryProvince(String deliveryProvince) { this.deliveryProvince = deliveryProvince; }
        public String getDeliveryCity() { return deliveryCity; }
        public void setDeliveryCity(String deliveryCity) { this.deliveryCity = deliveryCity; }
        public String getDeliveryDistrict() { return deliveryDistrict; }
        public void setDeliveryDistrict(String deliveryDistrict) { this.deliveryDistrict = deliveryDistrict; }
        public String getDeliveryAddress() { return deliveryAddress; }
        public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    }
}
