package com.blinkit.blinkit_backend.repository;

import com.blinkit.blinkit_backend.entity.Category;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CategoryRepository extends MongoRepository<Category, String> {

    List<Category> findByActiveTrue();

    List<Category> findByNameContainingIgnoreCase(String name);
}
