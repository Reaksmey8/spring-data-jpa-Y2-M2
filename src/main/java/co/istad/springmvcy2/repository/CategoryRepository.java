package co.istad.springmvcy2.repository;

import co.istad.springmvcy2.model.Category;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

    @Transactional
    @Modifying
    @Query("UPDATE Category c SET c.icon = ?1 WHERE c.id = ?2")
    void updateCategoryIcon(String icon, Integer id);



    @Query("SELECT c FROM Category c WHERE lower(c.name) LIKE lower(CONCAT('%', ?1, '%'))")
    List<Category> filterCategoriesByName(String name, Sort sort);

    List<Category> id(Integer id);
}
