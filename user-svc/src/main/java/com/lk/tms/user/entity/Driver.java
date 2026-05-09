package com.lk.tms.user.entity;

import com.lk.tms.database.BaseModel;
import com.lk.tms.database.CommonFieldSetter;
import com.mybatisflex.annotation.Table;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * @Author: LK
 * @Package: com.lk.tms.user.entity
 * @Project: tms
 * @ClassName: Driver
 * @Date: 2026/4/15 17:17
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
@Table(value = "base_driver", onInsert = CommonFieldSetter.class, onUpdate = CommonFieldSetter.class)
public class Driver extends BaseModel implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260403L;

    /**
     * 关联用户ID（关联tms_user表的id）
     */
    private Long userId;

    /**
     * 司机姓名
     */
    private String name;

    /**
     * 性别（0：未知，1：男，2：女）
     */
    private Integer sex;

    /**
     * 出生日期
     */
    private LocalDate birthday;

    /**
     * 驾驶证号
     */
    private String drivingLicense;

    /**
     * 身份证号
     */
    private String identificationCard;

    /**
     * 车牌号
     */
    private String licensePlateNumber;


}