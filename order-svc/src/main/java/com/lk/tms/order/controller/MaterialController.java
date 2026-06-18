package com.lk.tms.order.controller;

import com.lk.tms.common.ApiResponse;
import com.lk.tms.order.entity.Material;
import com.lk.tms.order.service.MaterialService;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "物料管理")
@RestController
@RequestMapping("/v1/material")
public class MaterialController {

    private final MaterialService materialService;

    public MaterialController(MaterialService materialService) {
        this.materialService = materialService;
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询物料")
    public ApiResponse<Page<Material>> page(
            @RequestParam(defaultValue = "1") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String materialCode,
            @RequestParam(required = false) String materialName) {
        QueryWrapper wrapper = QueryWrapper.create()
                .where("is_delete = ?", Boolean.FALSE);
        if (materialCode != null && !materialCode.isBlank()) {
            wrapper.and("material_code like ?", "%" + materialCode.trim() + "%");
        }
        if (materialName != null && !materialName.isBlank()) {
            wrapper.and("material_name like ?", "%" + materialName.trim() + "%");
        }
        wrapper.orderBy("id desc");
        return ApiResponse.ok(materialService.page(Page.of(pageNumber, pageSize), wrapper));
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询物料详情")
    public ApiResponse<Material> detail(@PathVariable Integer id) {
        Material material = materialService.getById(id);
        if (material == null || Boolean.TRUE.equals(material.getIsDelete())) {
            return ApiResponse.failure("物料不存在");
        }
        return ApiResponse.ok(material);
    }

    @PostMapping
    @Operation(summary = "新增物料")
    public ApiResponse<Void> add(@RequestBody Material material) {
        materialService.save(material);
        return ApiResponse.ok();
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新物料")
    public ApiResponse<Void> update(@PathVariable Integer id, @RequestBody Material material) {
        material.setId(id);
        materialService.updateById(material);
        return ApiResponse.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除物料（逻辑删除）")
    public ApiResponse<Void> delete(@PathVariable Integer id) {
        materialService.removeById(id);
        return ApiResponse.ok();
    }
}
