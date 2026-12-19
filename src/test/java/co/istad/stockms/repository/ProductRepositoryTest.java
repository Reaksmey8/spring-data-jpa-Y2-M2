package co.istad.stockms.repository;

import co.istad.stockms.model.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class ProductRepositoryTest {

    @Autowired
    private ProductRepository repository;

    @Test
    void testFindAvailableProducts(){
        List<Product> productList = repository.findAvailableProducts(true, 10);

        productList.forEach(product -> {
            System.out.println("Products found : " + product.getId() + " - " + product.getName());
        });
    }


}
