package com.lk.tms.user.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户联系方式绑定入参。
 */
@Data
@Schema(name = "UserBindingDTO", description = "用户手机号和邮箱绑定参数")
public class UserBindingDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260402L;

    /**
     * 需要绑定联系方式的用户ID。
     */
    @NotNull(message = "用户ID不能为空")
    @Positive(message = "用户ID必须大于0")
    @Schema(description = "用户ID", example = "1")
    private Integer userId;

    /**
     * 手机号：11位大陆手机号格式。
     */
    @NotNull(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    @Schema(description = "手机号", example = "13800138000")
    private String tel;

    /**
     * 邮箱：标准邮箱格式。
     */
    @NotNull(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    @Schema(description = "邮箱", example = "demo@example.com")
    private String email;
}
