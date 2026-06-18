package com.lk.tms.order.controller;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.lk.tms.common.ApiResponse;
import com.lk.tms.order.pojo.dto.OrderPageDTO;
import com.lk.tms.order.pojo.dto.OrderSyncDTO;
import com.lk.tms.order.pojo.dto.UpdateOrderStatusDTO;
import com.lk.tms.order.pojo.vo.OrderDetailVO;
import com.lk.tms.order.service.OrderService;
import com.mybatisflex.core.paginate.Page;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;
import java.util.TreeMap;


@Tag(name = "订单管理")
@RestController
@RequestMapping("/v1/order")
public class OrderController {
    private static final Gson GSON = new GsonBuilder().create();
    private final OrderService orderService;
    @Value("${app.secret}")
    private String secret;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/sync")
    @Operation(summary = "订单数据同步")
    public ApiResponse<Void> sync(@RequestBody OrderSyncDTO dto,
                                  @RequestParam("appKey") String key,
                                  @RequestParam("signature") String signature) {
        String json = GSON.toJson(dto);
        TreeMap<String, Object> map = GSON.fromJson(json, TypeToken.get(TreeMap.class).getType());
        json = GSON.toJson(map);
        String text = key + json + secret;
        String md5 = DigestUtils.md5DigestAsHex(text.getBytes());
        if (!Objects.equals(signature, md5)) {
            return ApiResponse.failure("签名错误");
        }
        orderService.sync(dto);
        return ApiResponse.ok();
    }

    @GetMapping("/page")
    @Operation(summary = "分页查询订单")
    public ApiResponse<Page<OrderDetailVO>> page(@Valid OrderPageDTO dto) {
        return ApiResponse.ok(orderService.page(dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "查询订单详情")
    public ApiResponse<OrderDetailVO> detail(@PathVariable Integer id) {
        return ApiResponse.ok(orderService.detail(id));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "删除订单（逻辑删除）")
    public ApiResponse<Void> delete(@PathVariable Integer id) {
        orderService.delete(id);
        return ApiResponse.ok();
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "更新订单状态")
    public ApiResponse<Void> updateStatus(@PathVariable Integer id, @Valid @RequestBody UpdateOrderStatusDTO dto) {
        orderService.updateStatus(id, dto.getNewStatus());
        return ApiResponse.ok();
    }
}