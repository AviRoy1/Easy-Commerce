package com.project.easyecomm.products.service;

import com.project.easyecomm.products.dto.PagedResponse;
import com.project.easyecomm.products.dto.ProductDto;
import com.project.easyecomm.products.dto.ReviewDto;
import com.project.easyecomm.products.entity.Product;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public interface ProductService {

    PagedResponse<ProductDto> getAllProducts(int page, int size);

    ProductDto createProduct(ProductDto requestDto);

    ProductDto getProductById(UUID productId);

    PagedResponse<ProductDto> getProductByCategory(String category, int page, int size);

    ProductDto updateProduct(ProductDto productDto);

    ProductDto addCategoryToProduct(UUID productId, Long categoryId);

    ProductDto removeCategoryFromProduct(UUID productId, Long categoryId);

    ProductDto addReviewToProduct(UUID productId, ReviewDto review);

}
