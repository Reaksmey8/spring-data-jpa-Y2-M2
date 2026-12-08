package co.istad.springmvcy2.controller.category;

import co.istad.springmvcy2.dto.category.CategoryResponse;
import co.istad.springmvcy2.dto.category.CreateCategoryRequest;
import co.istad.springmvcy2.dto.category.UpdateCategoryRequest;
import co.istad.springmvcy2.service.category.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PatchMapping("{id}")
    public CategoryResponse updateById(
            @PathVariable Integer id,
            @RequestBody @Valid UpdateCategoryRequest updateCategoryRequest){
        return categoryService.updateById(id, updateCategoryRequest);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Integer id){
        categoryService.deleteById(id);
    }

    @GetMapping
    public Page<CategoryResponse> getWithPage(
           @RequestParam(required = false ,defaultValue = "0") int pageNumber,
           @RequestParam(required = false, defaultValue = "5") int pageSize){

        return categoryService.getWithPage(pageNumber, pageSize);
    }

    @GetMapping("{id}")
    public CategoryResponse getById(@PathVariable Integer id){
        return categoryService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createNew (
            @RequestBody @Valid CreateCategoryRequest createCategoryRequest){
        return categoryService.createNew(createCategoryRequest);
    }

}
