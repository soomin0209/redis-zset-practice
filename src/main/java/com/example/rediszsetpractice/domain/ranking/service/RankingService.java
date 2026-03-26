package com.example.rediszsetpractice.domain.ranking.service;

import com.example.rediszsetpractice.domain.ranking.model.RankingDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ZSetOperations.TypedTuple;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

import static com.example.rediszsetpractice.domain.category.service.CategoryService.CATEGORY_DAILY_KEY;
import static com.example.rediszsetpractice.domain.category.service.CategoryService.CATEGORY_KEY;

@Service
@RequiredArgsConstructor
public class RankingService {

    private final StringRedisTemplate stringRedisTemplate;

    public List<RankingDto> findCategoryTopN(int limit) {
        Set<TypedTuple<String>> result = stringRedisTemplate.opsForZSet()
                .reverseRangeWithScores(CATEGORY_KEY, 0, limit - 1);

        if (result == null || result.isEmpty()){
            return List.of();
        }

        return result.stream()
                .map(tuple -> new RankingDto(tuple.getValue(), tuple.getScore() != null ? tuple.getScore() : 0.0))
                .toList();
    }

    public List<RankingDto> findCategoryTop3InLast3Days(LocalDate standardDate) {
        List<String> keys = List.of(
                CATEGORY_DAILY_KEY + standardDate,
                CATEGORY_DAILY_KEY + standardDate.minusDays(1),
                CATEGORY_DAILY_KEY + standardDate.minusDays(2)
        );

        String destKey = "category:rank:last3days:" + standardDate;

        stringRedisTemplate.opsForZSet().unionAndStore(
                keys.getFirst(), // key
                keys.subList(1, keys.size()), // otherKeys
                destKey
        );

        Set<TypedTuple<String>> result = stringRedisTemplate.opsForZSet()
                .reverseRangeWithScores(destKey, 0, 2);

        if (result == null || result.isEmpty()){
            return List.of();
        }

        return result.stream()
                .map(tuple -> new RankingDto(tuple.getValue(), tuple.getScore() != null ? tuple.getScore() : 0.0))
                .toList();
    }
}
