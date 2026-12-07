package co.istad.springmvcy2.service.product;

import co.istad.springmvcy2.dto.product.CreateProductRequest;
import co.istad.springmvcy2.dto.product.ProductResponse;
import co.istad.springmvcy2.dto.product.UpdateProductRequest;
import co.istad.springmvcy2.mapper.product.ProductMapper;
import co.istad.springmvcy2.model.Product;
import co.istad.springmvcy2.repository.product.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    @Override
    public ProductResponse updateById(UUID id, UpdateProductRequest updateProductRequest) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product with id not found"));

        productMapper.fromUpdateProductRequest(updateProductRequest, product);

        Product updateProduct = productRepository.save(product);

        return productMapper.toProductResponse(updateProduct);
    }

    @Override
    public void deleteById(UUID id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Product with id not found"));
        productRepository.delete(product);
    }

    @Override
    public Page<ProductResponse> getWithPage(int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        Page<Product> products = productRepository.findAll(pageable);

        return products.map(productMapper::toProductResponse);
    }

    @Override
    public ProductResponse getById(UUID id) {

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Product with id: " + id + "Not found"));

        return productMapper.toProductResponse(product);
    }

    @Override
    public ProductResponse createNew(CreateProductRequest createProductRequest) {
        // Validation
        // check name in db exist or not
        String name = createProductRequest.name().trim();
        if (productRepository.existsByNameIgnoreCase(name)){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Name already exists");
        }
        // if no stock set available false
        boolean available = createProductRequest.isAvailable() == null || createProductRequest.isAvailable();
        if (createProductRequest.quantity() == 0){
            available = false;
        }


        // DTO -> ENTITY
        Product product = productMapper.toProduct(createProductRequest);
        product.setName(name);
        product.setIsAvailable(available);
        // save
        Product savedProducts = productRepository.save(product);
        // Entity -> DTO
        return productMapper.toProductResponse(savedProducts);
    }
}
