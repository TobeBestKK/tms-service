package com.lk.tms.database;

import com.mybatisflex.core.audit.AuditManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class MyBatisFlexConfig {
    public MyBatisFlexConfig() {
        AuditManager.setAuditEnable(true);
        AuditManager.setMessageCollector(auditMessage -> {
            log.info("执行SQL:{}, 耗时:{}ms", auditMessage.getFullSql(), auditMessage.getElapsedTime());
        });
    }
}