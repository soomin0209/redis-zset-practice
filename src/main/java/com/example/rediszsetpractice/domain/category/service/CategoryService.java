package com.example.rediszsetpractice.domain.category.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final StringRedisTemplate stringRedisTemplate;
    public static final String CATEGORY_KEY = "category";
    public static final String CATEGORY_DAILY_KEY = "category:";


    public String findCategoryInfo(String category) {
        stringRedisTemplate.opsForZSet().incrementScore(CATEGORY_KEY, category, 1);
        return category + " 조회";
    }

    public String findCategoryInfoByDate(String category, LocalDate currentDate) {
        String key = CATEGORY_DAILY_KEY + currentDate.toString();
        stringRedisTemplate.opsForZSet().incrementScore(key, category, 1);
        return category + " 조회";
    }
}
