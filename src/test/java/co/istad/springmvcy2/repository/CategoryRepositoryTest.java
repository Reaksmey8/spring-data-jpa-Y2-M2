package co.istad.springmvcy2.repository;

import co.istad.springmvcy2.model.Category;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootTest
public class CategoryRepositoryTest {

    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    void testUpdateCategoryIcon(){
        Integer id = 1;
        String icon = "electronics.png";
        categoryRepository.updateCategoryIcon(icon, id);
    }

    @Test
    void testFilterCategoriesByName(){
        String name = "nic";
        Sort sort = Sort.by(Sort.Direction.ASC, "name");
        List<Category> categories = categoryRepository.filterCategoriesByName(name, sort);
        categories.forEach(category -> {
            System.out.println("Category found: " + category.getId() + " - " + category.getName());
        });
    }

}
