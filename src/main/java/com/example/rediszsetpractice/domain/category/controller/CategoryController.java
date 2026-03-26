package com.example.rediszsetpractice.domain.category.controller;

import com.example.rediszsetpractice.domain.category.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping("/{category}")
    public ResponseEntity<String> findCategoryInfo(@PathVariable String category) {
        return ResponseEntity.ok(categoryService.findCategoryInfo(category));
    }
}
