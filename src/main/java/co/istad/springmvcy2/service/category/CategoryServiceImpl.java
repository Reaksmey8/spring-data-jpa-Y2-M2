package co.istad.springmvcy2.service.category;

import co.istad.springmvcy2.dto.category.CategoryResponse;
import co.istad.springmvcy2.dto.category.CreateCategoryRequest;
import co.istad.springmvcy2.mapper.category.CategoryMapper;
import co.istad.springmvcy2.model.Category;
import co.istad.springmvcy2.repository.category.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse createNew(CreateCategoryRequest createCategoryRequest) {
        // TODO:
        // Validation name exists
        if (categoryRepository.existsByName(createCategoryRequest.name())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "name already exist");
        }

        // 1. map DTO -> Entity
        Category category = categoryMapper.toCategory(createCategoryRequest);
        // 2. save database
        Category savedCreateNew = categoryRepository.save(category);
        // 3. return map Entity DTO
        return categoryMapper.toCategoryResponse(savedCreateNew);
    }
}
