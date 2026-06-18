package com.lk.tms;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 用户服务启动类。
 */

@SpringBootApplication
@EnableDubbo
@MapperScan("com.lk.tms.*.mapper")
public class UserSvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(UserSvcApplication.class, args);
    }
}
