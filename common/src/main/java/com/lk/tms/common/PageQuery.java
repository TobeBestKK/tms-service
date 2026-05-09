package com.lk.tms.common;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

    /**
     * 通用分页查询参数基类。
     * 设计目的：
     * 1) 统一各查询 DTO 的分页字段；
     * 2) 避免每个接口重复定义 pageNumber/pageSize。
     */
    @Data
    @Schema(name = "PageQuery", description = "通用分页参数")
    public class PageQuery implements Serializable {
        @Serial
        private static final long serialVersionUID = 20260305L;

        /**
         * 页码（从1开始）。
         */
        @Schema(description = "页码（从1开始）", example = "1", minimum = "1")
        private int pageNumber = 1;

        /**
         * 每页条数（建议控制在合理范围内，防止大分页）。
         */
        @Schema(description = "每页条数", example = "10", minimum = "1", maximum = "200")
        private int pageSize = 10;
    }