package co.istad.springmvcy2.repository;

import co.istad.springmvcy2.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {


    @Query("""
        SELECT p FROM Product p
        WHERE p.isAvailable = ?1
        AND p.quantity >= ?2
    """)
    List<Product> findAvailableProducts(Boolean isAvailable, Integer qty);

    @Query("SELECT p FROM Product p WHERE p.category.id = ?1")

    List<Product> filterCategory(Integer categoryId);

}
