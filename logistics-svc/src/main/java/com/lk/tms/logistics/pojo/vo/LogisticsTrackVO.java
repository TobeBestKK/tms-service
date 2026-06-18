package com.lk.tms.logistics.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;

/**
 * 物流轨迹视图对象，包含订单基本信息和物流记录列表。
 */
@Data
@Schema(name = "LogisticsTrackVO", description = "物流轨迹视图对象")
public class LogisticsTrackVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260618L;

    @Schema(description = "订单ID")
    private Integer orderId;

    @Schema(description = "订单编码")
    private String orderCode;

    @Schema(description = "客户名称")
    private String customer;

    @Schema(description = "订单状态")
    private String orderStatus;

    @Schema(description = "承运公司")
    private String carrierCompany;

    @Schema(description = "发货日期")
    private LocalDate deliveryDate;

    @Schema(description = "收货省份")
    private String deliveryProvince;

    @Schema(description = "收货城市")
    private String deliveryCity;

    @Schema(description = "收货区/县")
    private String deliveryDistrict;

    @Schema(description = "收货详细地址")
    private String deliveryAddress;

    @Schema(description = "物流记录列表（按时间倒序）")
    private List<LogisticsRecordVO> records;
}
