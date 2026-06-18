package com.lk.tms.site.entity;

import com.mybatisflex.annotation.Table;
import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 站点表 实体类。
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "base_site", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class Site extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 站点编码
     */
    private String siteCode;

    /**
     * 站点名称
     */
    private String siteName;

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
