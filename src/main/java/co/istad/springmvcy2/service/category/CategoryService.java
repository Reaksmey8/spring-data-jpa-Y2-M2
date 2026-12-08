package co.istad.springmvcy2.service.category;

import co.istad.springmvcy2.dto.category.CategoryResponse;
import co.istad.springmvcy2.dto.category.CreateCategoryRequest;
import co.istad.springmvcy2.dto.category.UpdateCategoryRequest;
import org.springframework.data.domain.Page;

public interface CategoryService {

    public CategoryResponse updateById(Integer id, UpdateCategoryRequest updateCategoryRequest);

    public void deleteById(Integer id);

    public Page<CategoryResponse> getWithPage(int pageNumber, int pageSize);

    public CategoryResponse getById(Integer id);

    public CategoryResponse createNew(CreateCategoryRequest createCategoryRequest);


}
