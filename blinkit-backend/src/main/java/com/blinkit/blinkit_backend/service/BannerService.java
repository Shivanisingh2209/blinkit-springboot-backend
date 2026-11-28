package com.blinkit.blinkit_backend.service;

import com.blinkit.blinkit_backend.entity.Banner;
import com.blinkit.blinkit_backend.repository.BannerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BannerService {

    private final BannerRepository bannerRepository;

    public BannerService(BannerRepository bannerRepository) {
        this.bannerRepository = bannerRepository;
    }

    public Banner addBanner(Banner banner) {
        return bannerRepository.save(banner);
    }

    public List<Banner> getAllBanners() {
        return bannerRepository.findAll();
    }

    public List<Banner> getActiveBanners() {
        return bannerRepository.findByActiveTrue();
    }

    public Optional<Banner> getBannerById(String id) {
        return bannerRepository.findById(id);
    }

    public void deleteBanner(String id) {
        bannerRepository.deleteById(id);
    }
}
