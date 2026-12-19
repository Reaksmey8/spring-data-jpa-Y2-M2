package co.istad.stockms.repository;

import co.istad.stockms.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, String> {


    @Query("""

SELECT p FROM Product p
where p.isAvailable = ?1
AND
p.alertQuantity >= :qty
""")
    List<Product> findAvailableProducts(Boolean isAvailable, Integer qty);

    @Query("SELECT p FROM Product p WHERE p.category.id = ?1")
    List<Product> filterCategory(Integer categoryId);

}
