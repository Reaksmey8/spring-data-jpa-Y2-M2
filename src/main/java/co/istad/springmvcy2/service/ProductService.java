package co.istad.springmvcy2.service;

import co.istad.springmvcy2.dto.CreateProductRequest;
import co.istad.springmvcy2.dto.ProductResponse;
import co.istad.springmvcy2.model.Product;

import java.util.List;

public interface ProductService {

    public List<ProductResponse> findProductAvailable(Boolean isAvailable, Integer qty);

    public Product createNew(CreateProductRequest createProductRequest);

}
