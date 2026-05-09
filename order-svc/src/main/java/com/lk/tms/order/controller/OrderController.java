package com.lk.tms.order.controller;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.lk.tms.common.ApiResponse;
import com.lk.tms.order.pojo.dto.OrderSyncDTO;
import com.lk.tms.order.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import java.util.Objects;
import java.util.TreeMap;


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
                                  @RequestParam("appKey") String appKey,
                                  @RequestParam("sign") String sign) {
        String json = GSON.toJson(dto);
        TreeMap<String, Object> map = GSON.fromJson(json, TypeToken.get(TreeMap.class).getType());
        json = GSON.toJson(map);
        String text = appKey + json + secret;
        String md5 = DigestUtils.md5DigestAsHex(text.getBytes());
        if (!Objects.equals(sign, md5)) {
            return ApiResponse.failure("签名错误");
        }
        orderService.sync(dto);
        return ApiResponse.ok();
    }
}