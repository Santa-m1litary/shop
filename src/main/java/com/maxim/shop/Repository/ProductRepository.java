package com.maxim.shop.Repository;

import com.maxim.shop.Entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository  extends JpaRepository<Product,Long> {
   List<Product> findByNameContainingIgnoreCase(String name);
// - findByName — поиск по полю name.
//- Containing — название может содержать искомую строку.
//- IgnoreCase — регистр букв не учитывается.
//- List<Product> — возвращается список найденных товаров.
}
