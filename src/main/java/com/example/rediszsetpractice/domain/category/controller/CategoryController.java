package com.example.rediszsetpractice.domain.category.controller;

import com.example.rediszsetpractice.domain.category.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/{category}")
    public ResponseEntity<String> findCategoryInfo(@PathVariable String category) {
        return ResponseEntity.ok(categoryService.findCategoryInfo(category));
    }

    @GetMapping("/{category}/date")
    public ResponseEntity<String> findCategoryInfoByDate(@PathVariable String category, @RequestParam LocalDate currentDate) {
        return ResponseEntity.ok(categoryService.findCategoryInfoByDate(category, currentDate));
    }
}
