package com.lk.tms.order.controller;

import com.lk.tms.common.ApiResponse;
import com.lk.tms.order.pojo.dto.CreateReturnOrderDTO;
import com.lk.tms.order.pojo.dto.OrderPageDTO;
import com.lk.tms.order.pojo.dto.UpdateOrderStatusDTO;
import com.lk.tms.order.pojo.vo.ReturnOrderDetailVO;
import com.lk.tms.order.service.ReturnOrderService;
import com.mybatisflex.core.paginate.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

/**
 * 退货单管理 控制层。
 */
@Tag(name = "退货单管理")
@RestController
@RequestMapping("/v1/return-order")
public class ReturnOrderController {

    private final ReturnOrderService returnOrderService;

    public ReturnOrderController(ReturnOrderService returnOrderService) {
        this.returnOrderService = returnOrderService;
    }

    @PostMapping
    @Operation(summary = "创建退货单")
    public ApiResponse<Void> create(@Valid @RequestBody CreateReturnOrderDTO dto) {
        returnOrderService.create(dto);
        return ApiResponse.ok();
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询退货单")
    public ApiResponse<Page<ReturnOrderDetailVO>> page(@Valid OrderPageDTO dto) {
        return ApiResponse.ok(returnOrderService.page(dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询退货单详情")
    public ApiResponse<ReturnOrderDetailVO> detail(@PathVariable Integer id) {
        return ApiResponse.ok(returnOrderService.detail(id));
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "更新退货单状态")
    public ApiResponse<Void> updateStatus(@PathVariable Integer id, @Valid @RequestBody UpdateOrderStatusDTO dto) {
        returnOrderService.updateStatus(id, dto.getNewStatus());
        return ApiResponse.ok();
    }
}
