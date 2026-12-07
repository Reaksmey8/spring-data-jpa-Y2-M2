package co.istad.springmvcy2.mapper.category;

import co.istad.springmvcy2.dto.category.CategoryResponse;
import co.istad.springmvcy2.dto.category.CreateCategoryRequest;
import co.istad.springmvcy2.model.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    // DTO TO ENTITY
    Category toCategory(CreateCategoryRequest createCategoryRequest);

    // ENTITY -> DTO
    CategoryResponse toCategoryResponse(Category category);

}
