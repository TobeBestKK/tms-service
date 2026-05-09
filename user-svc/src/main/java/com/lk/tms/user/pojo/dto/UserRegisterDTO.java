package com.lk.tms.user.pojo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

    /**
     * 用户注册入参。

     * 使用 Bean Validation 在控制层进行基础参数校验。
     */
    @Data
    @Schema(name = "UserRegisterDTO", description = "用户注册参数")
    public class UserRegisterDTO implements Serializable {

        @Serial
        private static final long serialVersionUID = 20260314L;

        /**
         * 用户名：必填，长度 3~32。
         */
        @NotBlank(message = "用户名不能为空")
        @Size(min = 3, max = 32, message = "用户名长度需在3-32之间")
        @Schema(description = "用户名", example = "zhangsan")
        private String username;

        /**
         * 密码：必填，长度 6~64。
         */
        @NotBlank(message = "密码不能为空")
        @Size(min = 6, max = 64, message = "密码长度需在6-64之间")
        @Schema(description = "密码", example = "123456")
        private String password;
    }