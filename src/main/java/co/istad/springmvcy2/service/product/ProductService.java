package co.istad.springmvcy2.service.product;

import co.istad.springmvcy2.dto.product.CreateProductRequest;
import co.istad.springmvcy2.model.Product;

public interface ProductService {

    public Product createNew(CreateProductRequest createProductRequest);
}
