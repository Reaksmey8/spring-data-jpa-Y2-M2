package co.istad.springmvcy2.repository.product;

import co.istad.springmvcy2.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {

    List<Product> name(String name);

    boolean existsByNameIgnoreCase(String name);
}
