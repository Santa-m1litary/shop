package com.maxim.shop.config;


import com.maxim.shop.service.DiscountService;
import com.maxim.shop.service.ProductService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
@Configuration
public class AppConfig {
    @Bean
    public DiscountService discountService(){
        return new DiscountService();
    }
}