package com.lk.tms.site.service.impl;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.lk.tms.site.converter.SiteConverter;
import com.lk.tms.site.entity.Site;
import com.lk.tms.site.mapper.SiteMapper;
import com.lk.tms.site.pojo.dto.AddSiteDTO;
import com.lk.tms.site.pojo.dto.SitePageDTO;
import com.lk.tms.site.pojo.dto.UpdateSiteDTO;
import com.lk.tms.site.pojo.vo.SiteDetailVO;
import com.lk.tms.site.service.SiteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.Objects;

/**
 * 站点表 服务层实现。
 */
@Service
public class SiteServiceImpl extends ServiceImpl<SiteMapper, Site> implements SiteService {

    @Override
    @Transactional
    public void add(AddSiteDTO dto) {
        // 站点编码唯一性校验
        QueryWrapper wrapper = QueryWrapper.create()
                .from("base_site")
                .where("site_code = ?", dto.getSiteCode())
                .and("is_delete = ?", Boolean.FALSE);
        if (count(wrapper) > 0) {
            throw new IllegalArgumentException("站点编码已存在：" + dto.getSiteCode());
        }

        Site site = SiteConverter.INSTANCE.fromAddDTO(dto);
        save(site);
    }

    @Override
    public Page<SiteDetailVO> page(SitePageDTO dto) {
        int pageNumber = dto == null ? 1 : dto.getPageNumber();
        int pageSize = dto == null ? 10 : dto.getPageSize();
        if (pageNumber <= 0) {
            pageNumber = 1;
        }
        if (pageSize <= 0) {
            pageSize = 10;
        } else if (pageSize > 200) {
            pageSize = 200;
        }

        QueryWrapper wrapper = QueryWrapper.create()
                .where("is_delete = ?", Boolean.FALSE);

        if (dto != null) {
            if (StringUtils.hasText(dto.getSiteCode())) {
                wrapper.and("site_code like ?", "%" + dto.getSiteCode().trim() + "%");
            }
            if (StringUtils.hasText(dto.getSiteName())) {
                wrapper.and("site_name like ?", "%" + dto.getSiteName().trim() + "%");
            }
            if (StringUtils.hasText(dto.getProvince())) {
                wrapper.and("province = ?", dto.getProvince().trim());
            }
        }

        wrapper.orderBy("id desc");

        return pageAs(Page.of(pageNumber, pageSize), wrapper, SiteDetailVO.class);
    }

    @Override
    public SiteDetailVO detail(Integer id) {
        Objects.requireNonNull(id, "站点ID不能为空");
        Site site = getById(id);
        if (site == null || Boolean.TRUE.equals(site.getIsDelete())) {
            throw new IllegalArgumentException("站点不存在");
        }

        SiteDetailVO vo = new SiteDetailVO();
        vo.setId(site.getId());
        vo.setSiteCode(site.getSiteCode());
        vo.setSiteName(site.getSiteName());
        vo.setLongitude(site.getLongitude());
        vo.setLatitude(site.getLatitude());
        vo.setProvince(site.getProvince());
        vo.setCity(site.getCity());
        vo.setDistrict(site.getDistrict());
        vo.setAddress(site.getAddress());
        vo.setCreateTime(site.getCreateTime());
        vo.setCreateUser(site.getCreateUser());
        return vo;
    }

    @Override
    @Transactional
    public void update(Integer id, UpdateSiteDTO dto) {
        Objects.requireNonNull(id, "站点ID不能为空");
        Site site = getById(id);
        if (site == null || Boolean.TRUE.equals(site.getIsDelete())) {
            throw new IllegalArgumentException("站点不存在");
        }

        // 站点编码唯一性校验（排除自身）
        QueryWrapper wrapper = QueryWrapper.create()
                .from("base_site")
                .where("site_code = ?", dto.getSiteCode())
                .and("id != ?", id)
                .and("is_delete = ?", Boolean.FALSE);
        if (count(wrapper) > 0) {
            throw new IllegalArgumentException("站点编码已存在：" + dto.getSiteCode());
        }

        site.setSiteCode(dto.getSiteCode());
        site.setSiteName(dto.getSiteName());
        site.setLongitude(dto.getLongitude());
        site.setLatitude(dto.getLatitude());
        site.setProvince(dto.getProvince());
        site.setCity(dto.getCity());
        site.setDistrict(dto.getDistrict());
        site.setAddress(dto.getAddress());
        updateById(site);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        Objects.requireNonNull(id, "站点ID不能为空");
        Site site = getById(id);
        if (site == null || Boolean.TRUE.equals(site.getIsDelete())) {
            throw new IllegalArgumentException("站点不存在");
        }
        removeById(id);
    }
}
