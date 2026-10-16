package com.maxim.shop;

public class ApiError {
    private String message;
    private String field;

    public String getMessage() {
        return message;
    }

    public String getField() {
        return field;
    }

   public ApiError(String field, String message) {
       this.field = field;
       this.message = message;


    }
}