package co.istad.springmvcy2.service.category;

import co.istad.springmvcy2.dto.category.CategoryResponse;
import co.istad.springmvcy2.dto.category.CreateCategoryRequest;
import co.istad.springmvcy2.dto.category.UpdateCategoryRequest;
import co.istad.springmvcy2.mapper.category.CategoryMapper;
import co.istad.springmvcy2.model.Category;
import co.istad.springmvcy2.repository.category.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public CategoryResponse updateById(Integer id, UpdateCategoryRequest updateCategoryRequest) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category with id: " + id + " not found"));
        // map DTO -> Entity
        categoryMapper.fromUpdateCategoryRequest(updateCategoryRequest, category);
        // save
        Category updated = categoryRepository.save(category);
        // return Entity -> DTO
        return categoryMapper.toCategoryResponse(updated);
    }

    @Override
    public void deleteById(Integer id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category with id: " + id + " not found"));

        categoryRepository.delete(category);
    }

    @Override
    public Page<CategoryResponse> getWithPage(int pageNumber, int pageSize) {

        Sort sort = Sort.by(Sort.Direction.ASC, "id");
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        Page<Category> categories = categoryRepository.findAll(pageable);

        return categories.map(categoryMapper::toCategoryResponse);
    }

    @Override
    public CategoryResponse getById(Integer id) {

        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category with id: " + id + " not found"));

        return categoryMapper.toCategoryResponse(category);
    }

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
