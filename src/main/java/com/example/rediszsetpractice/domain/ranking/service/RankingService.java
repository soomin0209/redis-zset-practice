package com.example.rediszsetpractice.domain.ranking.service;

import com.example.rediszsetpractice.domain.ranking.model.RankingDto;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.ZSetOperations.TypedTuple;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

import static com.example.rediszsetpractice.domain.category.service.CategoryService.CATEGORY_KEY;

@Service
@RequiredArgsConstructor
public class RankingService {

    private final StringRedisTemplate stringRedisTemplate;

    public List<RankingDto> findCategoryTOPN(int limit) {
        Set<TypedTuple<String>> result = stringRedisTemplate.opsForZSet()
                .reverseRangeWithScores(CATEGORY_KEY, 0, limit - 1);

        if (result == null || result.isEmpty()){
            return List.of();
        }

        return result.stream()
                .map(tuple -> new RankingDto(tuple.getValue(), tuple.getScore() != null ? tuple.getScore() : 0.0))
                .toList();
    }
}
