package com.lk.tms.user.controller;

import com.lk.tms.common.ApiResponse;
import com.lk.tms.user.pojo.dto.AddDriverDTO;
import com.lk.tms.user.pojo.dto.DriverPageDTO;
import com.lk.tms.user.pojo.vo.DriverVO;
import com.lk.tms.user.service.DriverService;
import com.mybatisflex.core.paginate.Page;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * @Author: LK
 * @Package: com.lk.tms.user.controller
 * @Project: tms
 * @ClassName: DriverController
 * @Date: 2026/4/15 17:20
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

@RestController
@RequestMapping("/v1/driver")
public class DriverController {

    private final DriverService driverService;

    public DriverController(DriverService driverService) {
        this.driverService = driverService;
    }

    @PostMapping
    @Operation(summary = "添加司机接口")
    public ApiResponse<Void> add(@Valid @RequestBody AddDriverDTO dto) {
        driverService.add(dto);
        return ApiResponse.ok();
    }

    @GetMapping("/page")
    @Operation(summary = "司机分页查询")
    public ApiResponse<Page<DriverVO>> page(@Valid DriverPageDTO dto) {
        return ApiResponse.ok(driverService.page(dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询司机详情")
    public ApiResponse<DriverVO> detail(@PathVariable Integer id) {
        return ApiResponse.ok(driverService.detail(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "更新司机信息")
    public ApiResponse<Void> update(@PathVariable Integer id, @Valid @RequestBody AddDriverDTO dto) {
        driverService.update(id, dto);
        return ApiResponse.ok();
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除司机（逻辑删除）")
    public ApiResponse<Void> delete(@PathVariable Integer id) {
        driverService.delete(id);
        return ApiResponse.ok();
    }
}
