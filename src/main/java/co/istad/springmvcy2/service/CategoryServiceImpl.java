package co.istad.springmvcy2.service;

import co.istad.springmvcy2.dto.CategoryResponse;
import co.istad.springmvcy2.dto.UpdateCategoryRequest;
import co.istad.springmvcy2.mapper.CategoryMapper;
import co.istad.springmvcy2.model.Category;
import co.istad.springmvcy2.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse updateById(Integer id, UpdateCategoryRequest updateCategoryRequest) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category with id not found"));

        categoryMapper.fromUpdateRequest(updateCategoryRequest, category);

        Category updated = categoryRepository.save(category);

        return categoryMapper.mapCategoryToCategoryResponse(updated);
    }

    @Override
    public List<CategoryResponse> filterCategoryByName(String name, Sort sort) {

        if (name == null || name.isBlank()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Name not found");
        }
        // query
        List<Category> categories = categoryRepository.filterCategoriesByName(
                name.toLowerCase().trim(),
                Sort.by(Sort.Direction.ASC, "name")
        );
        return categories.stream()
                .map(categoryMapper::mapCategoryToCategoryResponse)
                .toList();
    }
}
