package com.lk.tms.order.entity;

import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import com.mybatisflex.annotation.Table;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "base_material", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class Material extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String erpId;

    private String materialCode;

    private String materialName;

    private String unit;

    private BigDecimal unitPrice;

    private String manufacturer;

    private BigDecimal weight;
}
