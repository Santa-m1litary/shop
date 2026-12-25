package com.maxim.shop;

public class ProductNotFoundException  extends  RuntimeException {

    public ProductNotFoundException(Long id){
        super("Product with id " + id + " not found");
    }

}
