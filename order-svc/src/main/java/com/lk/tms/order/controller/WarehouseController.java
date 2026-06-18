package com.lk.tms.order.controller;

import com.lk.tms.common.ApiResponse;
import com.lk.tms.order.entity.Warehouse;
import com.lk.tms.order.service.WarehouseService;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.query.QueryWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

@Tag(name = "仓库管理")
@RestController
@RequestMapping("/v1/warehouse")
public class WarehouseController {

    private final WarehouseService warehouseService;

    public WarehouseController(WarehouseService warehouseService) {
        this.warehouseService = warehouseService;
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询仓库")
    public ApiResponse<Page<Warehouse>> page(
            @RequestParam(defaultValue = "1") int pageNumber,
            @RequestParam(defaultValue = "10") int pageSize,
            @RequestParam(required = false) String warehouseCode,
            @RequestParam(required = false) String warehouseName) {
        QueryWrapper wrapper = QueryWrapper.create()
                .where("is_delete = ?", Boolean.FALSE);
        if (warehouseCode != null && !warehouseCode.isBlank()) {
            wrapper.and("warehouse_code like ?", "%" + warehouseCode.trim() + "%");
        }
        if (warehouseName != null && !warehouseName.isBlank()) {
            wrapper.and("warehouse_name like ?", "%" + warehouseName.trim() + "%");
        }
        wrapper.orderBy("id desc");
        return ApiResponse.ok(warehouseService.page(Page.of(pageNumber, pageSize), wrapper));
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询仓库详情")
    public ApiResponse<Warehouse> detail(@PathVariable Integer id) {
        Warehouse warehouse = warehouseService.getById(id);
        if (warehouse == null || Boolean.TRUE.equals(warehouse.getIsDelete())) {
            return ApiResponse.failure("仓库不存在");
        }
        return ApiResponse.ok(warehouse);
    }

    @PostMapping
    @Operation(summary = "新增仓库")
    public ApiResponse<Void> add(@RequestBody Warehouse warehouse) {
        warehouseService.save(warehouse);
        return ApiResponse.ok();
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新仓库")
    public ApiResponse<Void> update(@PathVariable Integer id, @RequestBody Warehouse warehouse) {
        warehouse.setId(id);
        warehouseService.updateById(warehouse);
        return ApiResponse.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除仓库（逻辑删除）")
    public ApiResponse<Void> delete(@PathVariable Integer id) {
        warehouseService.removeById(id);
        return ApiResponse.ok();
    }
}
