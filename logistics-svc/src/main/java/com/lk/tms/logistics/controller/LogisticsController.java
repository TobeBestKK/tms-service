package com.lk.tms.logistics.controller;

import com.lk.tms.common.ApiResponse;
import com.lk.tms.logistics.pojo.dto.LogisticsRecordDTO;
import com.lk.tms.logistics.service.LogisticsRecordService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author lk
 * @since 2026-05-14
 */
@RestController
@RequestMapping("/v1/logistics")
public class LogisticsController {
    private final LogisticsRecordService logisticsRecordService;

    public LogisticsController(LogisticsRecordService logisticsRecordService) {
        this.logisticsRecordService = logisticsRecordService;
    }

    @PostMapping("/accept")
    public ApiResponse<Void> accept(@RequestBody LogisticsRecordDTO dto) {
        logisticsRecordService.accept(dto);
        return ApiResponse.ok();
    }
}