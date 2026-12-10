package co.istad.springmvcy2.service;

import co.istad.springmvcy2.dto.CategoryResponse;
import co.istad.springmvcy2.dto.UpdateCategoryRequest;
import co.istad.springmvcy2.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CategoryService {

    public CategoryResponse updateById(Integer id, UpdateCategoryRequest updateCategoryRequest);

    public List<CategoryResponse> filterCategoryByName(String name, Sort sort);

}
