package com.maxim.shop.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public class ProductCreateDto {
    @NotBlank(message = "Name must not be blank")
    private String name;
    @NotNull
    @Positive(message = "Price must be positive")
    private BigDecimal price;

   public String getName(){
         return name;
   }

    public void setName(String name) {
        this.name = name;
    }
    public BigDecimal getPrice(){
        return price;
    }

    public void setPrice( BigDecimal price){
       this.price = price;
    }


}
