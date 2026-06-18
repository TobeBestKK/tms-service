package com.lk.tms.site.service;

import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.service.IService;
import com.lk.tms.site.entity.Site;
import com.lk.tms.site.pojo.dto.AddSiteDTO;
import com.lk.tms.site.pojo.dto.SitePageDTO;
import com.lk.tms.site.pojo.dto.UpdateSiteDTO;
import com.lk.tms.site.pojo.vo.SiteDetailVO;

/**
 * 站点表 服务层。
 */
public interface SiteService extends IService<Site> {

    /**
     * 新增站点。
     *
     * @param dto 站点信息
     */
    void add(AddSiteDTO dto);

    /**
     * 分页查询站点。
     *
     * @param dto 查询参数
     * @return 分页结果
     */
    Page<SiteDetailVO> page(SitePageDTO dto);

    /**
     * 查询站点详情。
     *
     * @param id 站点ID
     * @return 站点详情
     */
    SiteDetailVO detail(Integer id);

    /**
     * 更新站点。
     *
     * @param id  站点ID
     * @param dto 站点信息
     */
    void update(Integer id, UpdateSiteDTO dto);

    /**
     * 删除站点（逻辑删除）。
     *
     * @param id 站点ID
     */
    void delete(Integer id);
}
