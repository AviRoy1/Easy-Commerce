
package com.project.easyecomm.products.controlles;

import com.project.easyecomm.products.dto.PagedResponse;
import com.project.easyecomm.products.dto.ProductDto;
import com.project.easyecomm.products.dto.ReviewDto;
import com.project.easyecomm.products.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // Get all products with pagination
    @GetMapping
    public PagedResponse<ProductDto> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return productService.getAllProducts(page, size);
    }

    // Create a new product
    @PostMapping
    public ProductDto createProduct(@RequestBody ProductDto requestDto) {
        return productService.createProduct(requestDto);
    }

    // Get product by ID
    @GetMapping("/{productId}")
    public ProductDto getProductById(@PathVariable UUID productId) {
        return productService.getProductById(productId);
    }

    // Get products by category with pagination
    @GetMapping("/category/{category}")
    public PagedResponse<ProductDto> getProductByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return productService.getProductByCategory(category, page, size);
    }

    // Update product
    @PutMapping
    public ProductDto updateProduct(@RequestBody ProductDto productDto) {
        return productService.updateProduct(productDto);
    }

    // Add category to product
    @PostMapping("/{productId}/category/{categoryId}")
    public ProductDto addCategoryToProduct(
            @PathVariable UUID productId,
            @PathVariable Long categoryId) {

        return productService.addCategoryToProduct(productId, categoryId);
    }

    // Remove category from product
    @DeleteMapping("/{productId}/category/{categoryId}")
    public ProductDto removeCategoryFromProduct(
            @PathVariable UUID productId,
            @PathVariable Long categoryId) {

        return productService.removeCategoryFromProduct(productId, categoryId);
    }

    // Add review to product
    @PostMapping("/{productId}/reviews")
    public ProductDto addReviewToProduct(
            @PathVariable UUID productId,
            @RequestBody ReviewDto review) {

        return productService.addReviewToProduct(productId, review);
    }
}
