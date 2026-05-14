package com.lk.tms;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * @Author: LK
 * @Package: com.lk.tms
 * @Project: tms-service
 * @ClassName: OrderSvcApplication
 * @Date: 2026/5/9 01:27
 * @FileEffect: 描述该文件的作用（可根据自己内容填写）
 */

@SpringBootApplication
@EnableDubbo
@MapperScan("com.lk.tms.*.mapper")
public class OrderSvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(OrderSvcApplication.class, args);
    }
}
