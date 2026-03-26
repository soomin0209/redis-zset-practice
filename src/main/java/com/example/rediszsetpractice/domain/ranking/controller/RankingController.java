package com.example.rediszsetpractice.domain.ranking.controller;

import com.example.rediszsetpractice.domain.ranking.model.RankingDto;
import com.example.rediszsetpractice.domain.ranking.service.RankingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/ranking")
@RequiredArgsConstructor
public class RankingController {

    private final RankingService rankingService;

    @GetMapping("/categories")
    public ResponseEntity<List<RankingDto>> findCategoryTopN(@RequestParam(defaultValue = "3") int limit) {
        return ResponseEntity.ok(rankingService.findCategoryTopN(limit));
    }

    @GetMapping("/categories/last-3-days")
    public ResponseEntity<List<RankingDto>> findCategoryTop3InLast3Days(@RequestParam(required = false) LocalDate standardDate) {
        if (standardDate == null) {
            standardDate = LocalDate.now();
        }
        return ResponseEntity.ok(rankingService.findCategoryTop3InLast3Days(standardDate));
    }
}
