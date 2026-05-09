package com.lk.tms.common;

import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;

/**
 * 统一接口返回对象。
 * 约定返回结构：
 * code：业务状态码（0=成功，1=失败）
 * msg：提示信息（失败时通常有值）
 * data：返回数据（成功时通常有值）
 *
 * @author lk
 * @since 2026-03-02
 */
@Getter
public class ApiResponse<T> implements Serializable {

    /**
     * 成功状态码。
     */
    public static final int SUCCESS = 0;
    /**
     * 失败状态码。
     */
    public static final int ERROR = 1;
    /**
     * 序列化版本号，保证反序列化兼容性。
     */
    @Serial
    private static final long serialVersionUID = 20260302L;
    /**
     * 业务状态码：0 成功，1 失败。
     */
    private final int code;

    /**
     * 返回消息：失败原因或提示信息。
     */
    private final String msg;

    /**
     * 业务数据：成功时返回的具体数据。
     */
    private final T data;

    /**
     * 私有构造器：强制通过工厂方法创建，统一返回格式。
     */
    private ApiResponse(int code, T data, String msg) {
        this.code = code;
        this.data = data;
        this.msg = msg;
    }

    /**
     * 快速构造成功响应。
     *
     * @param data 成功时返回的数据
     * @param <T>  数据类型
     * @return 统一成功响应
     */
    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(SUCCESS, data, null);
    }

    /**
     * 快速构造失败响应。
     *
     * @param msg 失败提示信息
     * @param <T> 数据类型（通常可由调用方推断）
     * @return 统一失败响应
     */
    public static <T> ApiResponse<T> failure(String msg) {
        return new ApiResponse<>(ERROR, null, msg);
    }

    public static <T> ApiResponse<T> ok() {
        return new ApiResponse<>(SUCCESS, null, null);
    }

}