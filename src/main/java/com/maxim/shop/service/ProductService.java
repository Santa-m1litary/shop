package com.maxim.shop.service;

import com.maxim.shop.Entity.Product;
import com.maxim.shop.Repository.ProductRepository;
import com.maxim.shop.dto.ProductCreateDto;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    private String name;
    private final ProductRepository productRepository;



    public Optional<Product> getProduct(Long id) {
        return productRepository.findById(id);
    }

    public Page<Product> getAllProducts (Pageable pageable) {
        return  productRepository.findAll(pageable);
    }
    public List<Product> searchProductsByName (String name) {
        return productRepository.findByNameContainingIgnoreCase(name);

    }

    public  Optional<Product> updateProduct(Long id, ProductCreateDto productCreateDto) {
        Optional<Product> product = productRepository.findById(id);

        if (product.isPresent()) {
            Product p = product.get();
            p.setName(productCreateDto.getName());
            p.setPrice(productCreateDto.getPrice());
            productRepository.save(p);

           return Optional.of(p);

        }else  {
           return Optional.empty();
        }
    }

    public boolean deleteProduct(Long id) {
        Optional<Product> product = productRepository.findById(id);
        if (product.isPresent()) {
            productRepository.deleteById(id);
            return true;
        }else {
            return false;
        }
    }


    public ProductService (ProductRepository productRepository) {
        this.productRepository = productRepository;

    }

    public Product createProduct(ProductCreateDto  productCreateDto) {

        Product product = new Product();

        product.setName(productCreateDto.getName());
        product.setPrice(productCreateDto.getPrice());
         return productRepository.save(product);
    }


    @PostConstruct
    public void init(){
        System.out.println(" ProductService инициализовано");
    }

    @PreDestroy
    public void destroy(){
        System.out.println(" ProductService Видаленый ");
    }

    public void hello(){
        System.out.println("ProductService " + ":" + name);
    }



}
