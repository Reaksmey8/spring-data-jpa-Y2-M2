package co.istad.stockms.service;

import co.istad.stockms.dto.CreateProductRequest;
import co.istad.stockms.model.Product;
import co.istad.stockms.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;

    @Override
    public Product createNew(CreateProductRequest createProductRequest) {

        return null;
    }
}
