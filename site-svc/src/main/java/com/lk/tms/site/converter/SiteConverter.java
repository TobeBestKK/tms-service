package com.lk.tms.site.converter;

import com.lk.tms.site.entity.Site;
import com.lk.tms.site.pojo.dto.AddSiteDTO;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

/**
 * 站点转换器。
 */
@Mapper
public interface SiteConverter {

    SiteConverter INSTANCE = Mappers.getMapper(SiteConverter.class);

    Site fromAddDTO(AddSiteDTO dto);
}
