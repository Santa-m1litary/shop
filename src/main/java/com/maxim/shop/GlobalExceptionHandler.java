package com.maxim.shop;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.util.List;

import java.util.ArrayList;


// Класс для обработки ошибок Валидации Dto/
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationException(
            MethodArgumentNotValidException ex) {

        // Здесь сформируем ответ с ошибкой
        // Что здесь происходит:
        //- @ExceptionHandler — указывает, какое исключение обрабатывать.
        //- ResponseEntity.badRequest() — начинает формирование ответа со статусом HTTP 400.
        //- .body("Validation Failed") — задаёт текст ответа.
        //- return — возвращает сформированный ответ клиенту.
        //getFieldErrors() возвращает список объектов типа FieldError.
        // getDefaultMessage() Он возвращает сообщение, заданное для нарушения ограничения.

        List<ApiError> errors = new ArrayList<>();
        //List<String> errors — объявляем список, который будет хранить строки.
        //new ArrayList<String>() — создаём пустой список.
        //getFieldErrors() — получаем ошибки отдельных полей.
        //for — проходим по каждой ошибке.
        //getDefaultMessage() — получаем текст ошибки.
        //errors.add(...) — добавляем сообщение в список.

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            ApiError apiError = new ApiError(error.getField(), error.getDefaultMessage());
            errors.add(apiError);
            //getFieldErrors() — получаем ошибки валидации полей DTO.
            //error.getField() — получаем имя поля, например price.
            //error.getDefaultMessage() — получаем сообщение, например Price must be positive.
            //new ApiError(...) — создаём собственный объект ошибки.
            //errors.add(apiError) — добавляем его в список.
        }
        return ResponseEntity.badRequest().body(errors);
    }
    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity <ApiError> handleNotFound(ProductNotFoundException ex ){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiError("id", ex.getMessage()));
    }
}
