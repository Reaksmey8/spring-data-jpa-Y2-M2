package co.istad.springmvcy2.mapper.product;

import co.istad.springmvcy2.dto.product.CreateProductRequest;
import co.istad.springmvcy2.dto.product.ProductResponse;
import co.istad.springmvcy2.dto.product.UpdateProductRequest;
import co.istad.springmvcy2.model.Product;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    // convert createResponse to Entity
    Product toProduct(CreateProductRequest createProductRequest);

    // convert Entity to DTO
    ProductResponse toProductResponse(Product product);

    // Patch
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void fromUpdateProductRequest(UpdateProductRequest updateProductRequest, @MappingTarget Product product);

}
