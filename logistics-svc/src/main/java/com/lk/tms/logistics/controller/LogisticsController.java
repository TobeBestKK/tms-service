package com.lk.tms.logistics.controller;

import com.lk.tms.common.ApiResponse;
import com.lk.tms.logistics.pojo.dto.LogisticsPageDTO;
import com.lk.tms.logistics.pojo.dto.LogisticsRecordDTO;
import com.lk.tms.logistics.pojo.vo.LogisticsRecordVO;
import com.lk.tms.logistics.pojo.vo.LogisticsTrackVO;
import com.lk.tms.logistics.service.LogisticsRecordService;
import com.mybatisflex.core.paginate.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 物流管理 控制层。
 */
@Tag(name = "物流管理")
@RestController
@RequestMapping("/v1/logistics")
public class LogisticsController {
    private final LogisticsRecordService logisticsRecordService;

    public LogisticsController(LogisticsRecordService logisticsRecordService) {
        this.logisticsRecordService = logisticsRecordService;
    }

    @PostMapping("/accept")
    @Operation(summary = "接收物流操作记录")
    public ApiResponse<Void> accept(@RequestBody LogisticsRecordDTO dto) {
        logisticsRecordService.accept(dto);
        return ApiResponse.ok();
    }

    @GetMapping("/track/{orderId}")
    @Operation(summary = "按订单ID查询物流轨迹")
    public ApiResponse<LogisticsTrackVO> track(@PathVariable Integer orderId) {
        return ApiResponse.ok(logisticsRecordService.track(orderId));
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询物流记录")
    public ApiResponse<Page<LogisticsRecordVO>> page(@Valid LogisticsPageDTO dto) {
        return ApiResponse.ok(logisticsRecordService.page(dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询物流记录详情")
    public ApiResponse<LogisticsRecordVO> detail(@PathVariable Integer id) {
        return ApiResponse.ok(logisticsRecordService.detail(id));
    }
}