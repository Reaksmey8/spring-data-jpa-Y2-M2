package co.istad.springmvcy2.controller;

import co.istad.springmvcy2.dto.ProductResponse;
import co.istad.springmvcy2.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/available")
    public List<ProductResponse> findProductAvailable(
            @RequestParam Boolean isAvailable,
            @RequestParam Integer qty) {
        return productService.findProductAvailable(isAvailable, qty);
    }
}
