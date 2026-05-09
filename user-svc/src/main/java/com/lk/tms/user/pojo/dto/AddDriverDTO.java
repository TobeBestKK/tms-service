package com.lk.tms.user.pojo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;

/**
 * @Author: LK
 * @Package: com.lk.tms.user.pojo.dto
 * @Project: tms
 * @ClassName: AddDriverDTO
 * @Date: 2026/4/14 22:31
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */


@Data
public class AddDriverDTO implements Serializable {
    @Serial
    private static final long serialVersionUID = 20260403L;

    /**
     * 关联用户ID（关联tms_user表的id）
     */
    @NotNull(message = "用户ID不能为空")
    @Min(value = 1, message = "用户ID不合法")
    private Integer userId;

    /**
     * 司机姓名
     */
    @NotBlank(message = "司机姓名不能为空")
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