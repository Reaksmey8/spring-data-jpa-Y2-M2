package co.istad.springmvcy2.dto.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateCategoryRequest(

        @NotBlank(message = "Category name is required")
        @Size(min = 2, max = 30, message = "Category must be between 2 and 30")
        String name,

        @NotBlank(message = "Icon is required")
        String icon

) {
}
