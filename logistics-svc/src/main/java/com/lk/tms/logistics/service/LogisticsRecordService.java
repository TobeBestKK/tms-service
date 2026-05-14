package com.lk.tms.logistics.service;

import com.mybatisflex.core.service.IService;
import com.lk.tms.logistics.entity.LogisticsRecord;
import com.lk.tms.logistics.pojo.dto.LogisticsRecordDTO;

/**
 * TMS物流操作记录表 服务层。
 *
 * @author lk
 * @since 2026-05-14
 */
public interface LogisticsRecordService extends IService<LogisticsRecord> {

    void accept(LogisticsRecordDTO dto);
}