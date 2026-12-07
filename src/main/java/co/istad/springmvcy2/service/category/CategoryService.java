package co.istad.springmvcy2.service.category;

import co.istad.springmvcy2.dto.category.CategoryResponse;
import co.istad.springmvcy2.dto.category.CreateCategoryRequest;

public interface CategoryService {

    public CategoryResponse createNew(CreateCategoryRequest createCategoryRequest);


}
