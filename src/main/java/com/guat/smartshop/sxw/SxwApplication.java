package com.guat.smartshop.sxw;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.guat.smartshop.sxw.mapper")
public class SxwApplication {

    public static void main(String[] args) {
        SpringApplication.run(SxwApplication.class, args);
        System.out.println("🚀 智慧商品管理系统启动成功！");
        System.out.println("📦 访问地址: http://localhost:8080/product/list");
    }

}