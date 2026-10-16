package com.maxim.shop.service;

import org.springframework.stereotype.Service;
@Service
public class PriceService {

   private final DiscountService discountService;

    public PriceService(DiscountService discountService) {
        this.discountService = discountService;
        System.out.println("PriceService");
    }

    public void price() {
        System.out.println("PriceService работает");
        discountService.discount();
    }




}
