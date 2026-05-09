package com.lk.tms.user.converter;

import com.lk.tms.user.entity.Driver;
import com.lk.tms.user.pojo.dto.AddDriverDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * @Author: LK
 * @Package: com.lk.tms.user.converter
 * @Project: tms
 * @ClassName: DriverConverter
 * @Date: 2026/4/15 17:20
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

@Mapper
public interface DriverConverter {
    DriverConverter INSTANCE = Mappers.getMapper(DriverConverter.class);

    Driver fromDTO(AddDriverDTO dto);
}