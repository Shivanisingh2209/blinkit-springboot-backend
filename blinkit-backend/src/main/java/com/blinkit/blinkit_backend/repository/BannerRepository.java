package com.blinkit.blinkit_backend.repository;

import com.blinkit.blinkit_backend.entity.Banner;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface BannerRepository extends MongoRepository<Banner, String> {

    List<Banner> findByActiveTrue();
}
