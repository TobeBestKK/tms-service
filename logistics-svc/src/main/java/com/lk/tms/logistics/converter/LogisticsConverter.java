package com.lk.tms.logistics.converter;

import com.lk.tms.logistics.entity.LogisticsRecord;
import com.lk.tms.logistics.pojo.dto.LogisticsRecordDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @author lk
 * @since 2026-05-14
 */
@Mapper
public interface LogisticsConverter {
    LogisticsConverter INSTANCE = Mappers.getMapper(LogisticsConverter.class);

    LogisticsRecord dtoToEntity(LogisticsRecordDTO dto);
}