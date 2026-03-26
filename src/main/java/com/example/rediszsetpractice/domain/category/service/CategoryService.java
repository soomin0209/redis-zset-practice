package com.example.rediszsetpractice.domain.category.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final StringRedisTemplate stringRedisTemplate;
    public static final String CATEGORY_KEY = "category";

    public String findCategoryInfo(String category) {
        stringRedisTemplate.opsForZSet().incrementScore(CATEGORY_KEY, category, 1);
        return category + " 조회";
    }
}
