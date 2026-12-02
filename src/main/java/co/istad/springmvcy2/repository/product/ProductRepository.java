package co.istad.springmvcy2.repository.product;

import co.istad.springmvcy2.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {

    List<Product> name(String name);

    boolean existsByNameIgnoreCase(String name);
}
