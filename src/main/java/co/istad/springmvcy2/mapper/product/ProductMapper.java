package co.istad.springmvcy2.mapper.product;

import co.istad.springmvcy2.dto.product.CreateProductRequest;
import co.istad.springmvcy2.dto.product.ProductResponse;
import co.istad.springmvcy2.model.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    // convert createResponse to Entity
    Product toProduct(CreateProductRequest createProductRequest);

    // convert Entity to DTO
    ProductResponse toProductResponse(Product product);

}
