package com.lk.tms.ai.tool;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.function.Supplier;

@Slf4j
public class CurrentDateTimeTools implements Supplier<LocalDateTime> {
    @Override
    public LocalDateTime get() {
        log.info("大模型获取了当前时间");
        return LocalDateTime.now();
    }
}
