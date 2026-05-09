package com.lk.tms.user.pojo.dto;

import com.lk.tms.common.PageQuery;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;

    /**
     * 用户分页查询入参。

     * 说明：
     * 1) 继承 PageQuery 复用分页字段；
     * 2) 增加 username 作为业务查询条件。
     */
    @Data
    @EqualsAndHashCode(callSuper = true)
    @Schema(name = "UserQueryDTO", description = "用户分页查询参数")
    public class UserQueryDTO extends PageQuery {

        @Serial
        private static final long serialVersionUID = 20260314L;

        /**
         * 用户名模糊匹配关键字。
         */
        @Schema(description = "用户名（模糊匹配）", example = "zhang")
        private String username;
    }