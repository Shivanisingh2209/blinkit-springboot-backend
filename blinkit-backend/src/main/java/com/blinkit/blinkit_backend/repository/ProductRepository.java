package com.blinkit.blinkit_backend.repository;

import com.blinkit.blinkit_backend.entity.Product;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ProductRepository extends MongoRepository<Product, String> {

    List<Product> findByActiveTrue();

    List<Product> findByCategoryId(String categoryId);

    List<Product> findByCategoryIdAndActiveTrue(String categoryId);

    List<Product> findByNameContainingIgnoreCase(String name);
}
