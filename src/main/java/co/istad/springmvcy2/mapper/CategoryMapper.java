package co.istad.springmvcy2.mapper;

import co.istad.springmvcy2.dto.CategoryResponse;
import co.istad.springmvcy2.dto.UpdateCategoryRequest;
import co.istad.springmvcy2.model.Category;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse mapCategoryToCategoryResponse(Category category);

    // update
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void fromUpdateRequest(UpdateCategoryRequest updateCategoryRequest, @MappingTarget Category category);

}
