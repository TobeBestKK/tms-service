package com.lk.tms.file;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.lk.tms.file", "com.lk.tms.common"})
@MapperScan("com.lk.tms.file.mapper")
public class FileSvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(FileSvcApplication.class, args);
    }

}
