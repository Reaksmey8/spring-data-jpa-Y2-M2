package co.istad.springmvcy2.controller;

import co.istad.springmvcy2.dto.CategoryResponse;
import co.istad.springmvcy2.dto.UpdateCategoryRequest;
import co.istad.springmvcy2.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PatchMapping("/{id}")
    public CategoryResponse updateById(
            @PathVariable Integer id,
            @RequestBody UpdateCategoryRequest updateCategoryRequest) {
        return categoryService.updateById(id, updateCategoryRequest);
    }

    @GetMapping("/filter")
    public List<CategoryResponse> filterCategoryByName(
            @RequestParam String name) {
        return categoryService.filterCategoryByName(name, Sort.unsorted());
    }



}
