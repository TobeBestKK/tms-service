package com.lk.tms.user.pojo.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/*
 * 用户查询返回对象（视图对象）。
 * 说明：用于接口输出，避免直接暴露实体对象。
 */
@Data
@Schema(name = "UserVO", description = "用户返回对象")
public class UserVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 20260314L;

    /**
     * 用户名。
     */
    @Schema(description = "用户名", example = "zhangsan")
    private String username;

    /**
     * 密码（当前为加密后字符串）。
     * 建议：生产环境一般不在查询接口返回该字段。
     */
    @Schema(description = "密码（加密后）", example = "$2a$10$...")
    private String password;

    /**
     * 电话。
     */
    @Schema(description = "电话", example = "13800138000")
    private String tel;

    /**
     * 邮箱。
     */
    @Schema(description = "邮箱", example = "zhangsan@example.com")
    private String email;
}