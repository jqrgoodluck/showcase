package com.yunxuan.interfaces;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

/**
 * 云选商城架构演示版启动入口。
 * 扫描 com.yunxuan 包下的所有组件。
 */
@SpringBootApplication(scanBasePackages = "com.yunxuan")
public class ShowcaseApplication {
    public static void main(String[] args) {
        SpringApplication.run(ShowcaseApplication.class, args);
    }
}
