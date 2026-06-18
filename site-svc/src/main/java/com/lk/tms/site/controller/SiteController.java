package com.lk.tms.site.controller;

import com.lk.tms.common.ApiResponse;
import com.lk.tms.site.pojo.dto.AddSiteDTO;
import com.lk.tms.site.pojo.dto.SitePageDTO;
import com.lk.tms.site.pojo.dto.UpdateSiteDTO;
import com.lk.tms.site.pojo.vo.SiteDetailVO;
import com.lk.tms.site.service.SiteService;
import com.mybatisflex.core.paginate.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 站点管理 控制层。
 */
@Tag(name = "站点管理")
@RestController
@RequestMapping("/v1/site")
public class SiteController {

    private final SiteService siteService;

    public SiteController(SiteService siteService) {
        this.siteService = siteService;
    }

    @PostMapping
    @Operation(summary = "新增站点")
    public ApiResponse<Void> add(@Valid @RequestBody AddSiteDTO dto) {
        siteService.add(dto);
        return ApiResponse.ok();
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询站点")
    public ApiResponse<Page<SiteDetailVO>> page(@Valid SitePageDTO dto) {
        return ApiResponse.ok(siteService.page(dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询站点详情")
    public ApiResponse<SiteDetailVO> detail(@PathVariable Integer id) {
        return ApiResponse.ok(siteService.detail(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新站点")
    public ApiResponse<Void> update(@PathVariable Integer id, @Valid @RequestBody UpdateSiteDTO dto) {
        siteService.update(id, dto);
        return ApiResponse.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除站点（逻辑删除）")
    public ApiResponse<Void> delete(@PathVariable Integer id) {
        siteService.delete(id);
        return ApiResponse.ok();
    }
}
