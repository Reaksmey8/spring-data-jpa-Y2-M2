package co.istad.springmvcy2.mapper;

import co.istad.springmvcy2.dto.ProductResponse;
import co.istad.springmvcy2.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    // Entity -> DTO
    @Mapping(source = "quantity", target = "qty")
    ProductResponse mapProductToProductResponse(Product product);


}
