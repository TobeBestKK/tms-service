package com.lk.tms.user.pojo.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * @Author: LK
 * @Package: com.lk.tms.user.pojo.vo
 * @Project: tms
 * @ClassName: DriverVO
 * @Date: 2026/4/15 17:14
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

@Data
public class DriverVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260409L;

    private Integer id;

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

    /**
     * 用户名
     */
    private String username;

    /**
     * 联系电话
     */
    private String tel;

    /**
     * 邮箱
     */
    private String email;
}
