package co.istad.stockms.service;

import co.istad.stockms.dto.CreateProductRequest;
import co.istad.stockms.model.Product;

public interface ProductService {

    public Product createNew(CreateProductRequest createProductRequest);
}
