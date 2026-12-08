package co.istad.springmvcy2.mapper.category;

import co.istad.springmvcy2.dto.category.CategoryResponse;
import co.istad.springmvcy2.dto.category.CreateCategoryRequest;
import co.istad.springmvcy2.dto.category.UpdateCategoryRequest;
import co.istad.springmvcy2.model.Category;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    // DTO TO ENTITY
    Category toCategory(CreateCategoryRequest createCategoryRequest);

    // ENTITY -> DTO
    CategoryResponse toCategoryResponse(Category category);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void fromUpdateCategoryRequest(UpdateCategoryRequest updateProductRequest, @MappingTarget Category category);

}
