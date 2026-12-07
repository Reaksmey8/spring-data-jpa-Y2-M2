package co.istad.springmvcy2.service.product;

import co.istad.springmvcy2.dto.product.CreateProductRequest;
import co.istad.springmvcy2.dto.product.ProductResponse;
import co.istad.springmvcy2.dto.product.UpdateProductRequest;
import co.istad.springmvcy2.model.Product;
import org.springframework.data.domain.Page;

import java.util.UUID;

public interface ProductService {

    public ProductResponse updateById(UUID id, UpdateProductRequest updateProductRequest);

    void deleteById(UUID id);

    public Page<ProductResponse> getWithPage(int pageNumber, int pageSize);

    public ProductResponse getById(UUID id);

    public ProductResponse createNew(CreateProductRequest createProductRequest);

}
