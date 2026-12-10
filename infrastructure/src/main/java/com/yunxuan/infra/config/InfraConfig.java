package com.yunxuan.infra.config;

import com.yunxuan.domain.service.PricingService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * 基础设施配置类。
 * 领域层保持零框架依赖，因此领域服务在此显式声明为 Bean。
 * 这是「组合根」思想的体现：框架耦合集中在最外层。
 */
@Configuration
public class InfraConfig {

    @Bean
    public PricingService pricingService() {
        return new PricingService();
    }
}
