package co.istad.springmvcy2.service;

import co.istad.springmvcy2.dto.CreateProductRequest;
import co.istad.springmvcy2.dto.CreateUserRequest;
import co.istad.springmvcy2.dto.ProductResponse;
import co.istad.springmvcy2.mapper.ProductMapper;
import co.istad.springmvcy2.model.Product;
import co.istad.springmvcy2.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;

    private final ProductMapper productMapper;

    @Override
    public List<ProductResponse> findProductAvailable(Boolean isAvailable, Integer qty) {

        if (Boolean.FALSE.equals(isAvailable)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Product is not available");
        }

        if (qty == null || qty <= 0){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Product must be greater than 0");
        }

        // Query
        List<Product> products =productRepository.findAvailableProducts(isAvailable, qty);
        return products.stream()
                .map(productMapper::mapProductToProductResponse)
                .toList();
    }

    @Override
    public Product createNew(CreateProductRequest createProductRequest) {

        return null;
    }
}
