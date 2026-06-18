package com.lk.tms.order.entity;

import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import com.mybatisflex.annotation.Table;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "base_warehouse", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class Warehouse extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String warehouseCode;

    private String warehouseName;

    private String province;

    private String city;

    private String district;

    private String address;
}
