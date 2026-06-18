package com.lk.tms.site;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@EnableDubbo
@MapperScan("com.lk.tms.*.mapper")
public class SiteSvcApplication {
    public static void main(String[] args) {
        SpringApplication.run(SiteSvcApplication.class, args);
    }
}
