package com.maxim.shop.controller;
import com.maxim.shop.Entity.Product;
import com.maxim.shop.dto.ProductCreateDto;
import com.maxim.shop.service.PriceService;
import com.maxim.shop.service.ProductService;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;
@RestController
public class ProductController {
    private final ProductService productService;
    private final PriceService priceService;
    public ProductController(ProductService productService, PriceService priceService) {
        this.productService = productService;
        this.priceService = priceService;
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable Long id, @RequestBody ProductCreateDto productCreateDto) {
        Optional<Product> product = productService.updateProduct(id, productCreateDto);
        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product with id" + " " + id + " " + "not found");
        }
    }
    @DeleteMapping ("/product/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id){
       boolean deleted = productService.deleteProduct(id);
        if(deleted){
            return ResponseEntity.ok().build();
        }else  {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping("/product")
    public ResponseEntity<Product> createProduct(@RequestBody @Valid ProductCreateDto productCreateDto){
        Product product = productService.createProduct(productCreateDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }
    @GetMapping("/products")
    public Page<Product> getAllProducts(Pageable pageable) {
        return productService.getAllProducts(pageable);
    }
    @GetMapping("/hello")
    public void hello(){
         productService.hello();
    }
    @GetMapping("/prise")
    public void price(){
        priceService.price();
    }
    @GetMapping("/products/search")
    public List<Product> searchProductsByName(@RequestParam("name") String name){
        return productService.searchProductsByName(name);
    }
    @GetMapping("/product/{id}")
    public ResponseEntity<?> getProduct(@PathVariable Long id) {
        Optional<Product> product = productService.getProduct(id);
        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product with id" + " " + id + " " + "not found");
        }
    }

}