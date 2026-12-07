package co.istad.springmvcy2.controller.product;

import co.istad.springmvcy2.dto.product.CreateProductRequest;
import co.istad.springmvcy2.dto.product.ProductResponse;
import co.istad.springmvcy2.dto.product.UpdateProductRequest;
import co.istad.springmvcy2.service.product.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PatchMapping("{id}")
    public ProductResponse updateById(
            @PathVariable UUID id,
            @RequestBody @Valid UpdateProductRequest updateProductRequest){
        return productService.updateById(id, updateProductRequest);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable UUID id){
        productService.deleteById(id);
    }

    @GetMapping
    public Page<ProductResponse> getWithPage(
            @RequestParam(defaultValue = "0") int pageNumber,
            @RequestParam(defaultValue = "5") int pageSize){
        return productService.getWithPage(pageNumber, pageSize);
    }

    @GetMapping("{id}")
    public ProductResponse getProductById(@PathVariable UUID id){
        return productService.getById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createNew(
            @RequestBody @Valid CreateProductRequest createProductRequest){

        return productService.createNew(createProductRequest);
    }

}
