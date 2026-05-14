package com.lk.tms.logistics.service.impl;

import com.lk.tms.file.client.FileClient;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.lk.tms.logistics.converter.LogisticsConverter;
import com.lk.tms.logistics.entity.LogisticsRecord;
import com.lk.tms.logistics.mapper.LogisticsRecordMapper;
import com.lk.tms.logistics.pojo.dto.LogisticsRecordDTO;
import com.lk.tms.logistics.service.LogisticsRecordService;
import com.lk.tms.order.client.OrderClient;
import io.seata.spring.annotation.GlobalTransactional;
import org.apache.dubbo.config.annotation.DubboReference;
import org.springframework.stereotype.Service;

/**
 * TMS物流操作记录表 服务层实现。
 *
 * @author lk
 * @since 2026-05-14
 */
@Service
public class LogisticsRecordServiceImpl extends ServiceImpl<LogisticsRecordMapper, LogisticsRecord> implements LogisticsRecordService {
    @DubboReference
    private OrderClient orderClient;

    @DubboReference
    private FileClient fileClient;

    @Override
    @GlobalTransactional
    public void accept(LogisticsRecordDTO dto) {
        // 新增一条物流记录
        LogisticsRecord entity = LogisticsConverter.INSTANCE.dtoToEntity(dto);
        save(entity);
        // 修改订单的状态
        orderClient.updateOrderStatus(dto.getOrderId(), "运输中");
        // 保存文件
        fileClient.saveFiles(dto.getFileIds(), LogisticsRecord.class.getSimpleName(), String.valueOf(entity.getId()));
    }
}