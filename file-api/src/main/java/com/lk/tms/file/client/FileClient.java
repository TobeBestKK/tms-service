package com.lk.tms.file.client;

import java.util.List;

/**
 * 文件客户端接口，用于跨服务调用文件管理功能。
 *
 * @author lk
 * @since 2026-05-14
 */
public interface FileClient {
    /**
     * 将文件绑定到指定业务模块
     *
     * @param ids        文件ID列表
     * @param moduleName 模块名称
     * @param moduleId   模块主键
     */
    void saveFiles(List<Integer> ids, String moduleName, String moduleId);
}
