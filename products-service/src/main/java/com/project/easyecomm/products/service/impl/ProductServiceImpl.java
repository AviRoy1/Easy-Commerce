package com.project.easyecomm.products.service.impl;

import com.project.easyecomm.products.dto.CategoryDto;
import com.project.easyecomm.products.dto.PagedResponse;
import com.project.easyecomm.products.dto.ProductDto;
import com.project.easyecomm.products.dto.ReviewDto;
import com.project.easyecomm.products.entity.Category;
import com.project.easyecomm.products.entity.Product;
import com.project.easyecomm.products.entity.Review;
import com.project.easyecomm.products.repository.CategoryRepository;
import com.project.easyecomm.products.repository.ProductRepository;
import com.project.easyecomm.products.repository.ReviewRepository;
import com.project.easyecomm.products.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import org.springframework.data.domain.Pageable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ReviewRepository reviewRepository;


    @Override
    public PagedResponse<ProductDto> getAllProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> products = productRepository.findAll(pageable);
        return mapToPagedResponse(products.map(this::mapToProductDto));
    }

    private PagedResponse<ProductDto> mapToPagedResponse(Page<ProductDto> page) {
        return new PagedResponse<>(
                page.getContent(),
                page.getNumber(),
                page.getSize(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.isFirst(),
                page.isLast()
        );
    }

    private ProductDto mapToProductDto(Product p) {
        ProductDto productDto = new ProductDto();
        productDto.setId(p.getId());
        productDto.setShortDesc(p.getShortDesc());
        productDto.setLongDesc(p.getLongDesc());
        productDto.setName(p.getName());
        productDto.setImages(p.getImages());
        productDto.setCreatedAt(p.getCreatedAt());
        productDto.setUpdatedAt(p.getUpdatedAt());
        productDto.setLive(p.getLive());
        productDto.setPrice(p.getPrice());
        productDto.setDiscount(p.getDiscount());
        productDto.setCategories(p.getCategories()==null ? new ArrayList<>() : p.getCategories().stream().map(this::mapToCategoryDto).toList());
        productDto.setReviews(p.getReviews()==null ? new ArrayList<>() : p.getReviews().stream().map(this::mapToReviewDto).toList());
        return productDto;
    }

    private ReviewDto mapToReviewDto(Review review) {
        ReviewDto reviewDto = new ReviewDto();
        reviewDto.setId(review.getId());
        reviewDto.setComment(review.getComment());
        reviewDto.setTitle(review.getTitle());
        reviewDto.setRating(review.getRating());
        reviewDto.setCreatedAt(review.getCreatedAt());
        return reviewDto;
    }

    private CategoryDto mapToCategoryDto(Category category) {
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(category.getId());
        categoryDto.setTitle(category.getTitle());
        return categoryDto;
    }

    @Override
    public ProductDto createProduct(ProductDto p) {
        Product product = new Product();
        product.setShortDesc(p.getShortDesc());
        product.setLongDesc(p.getLongDesc());
        product.setName(p.getName());
//        product.setImages(p.getImages());
        product.setLive(p.getLive());
        product.setPrice(p.getPrice());
        product.setDiscount(p.getDiscount());
        product.setCategories(resolveCategory(p.getCategories()));
        product = productRepository.save(product);
        return mapToProductDto(product);
    }

    private List<Category> resolveCategory(List<CategoryDto> categoriesDto) {
        if(categoriesDto==null)
            return new ArrayList<>();
        List<Long> categoryIds = categoriesDto.stream().map(CategoryDto::getId).toList();
        return categoryRepository.findByIds(categoryIds);
    }

    @Override
    public ProductDto getProductById(UUID productId) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product Not Found."));

        return mapToProductDto(product);
    }

    @Override
    public PagedResponse<ProductDto> getProductByCategory(String category, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> pagedProducts = productRepository.fetchAllProductsByCategory(category, pageable);
        return mapToPagedResponse(pagedProducts.map(this::mapToProductDto));
    }

    @Override
    public ProductDto updateProduct(ProductDto productDto) {
        return null;
    }

    @Override
    public ProductDto addCategoryToProduct(UUID productId, Long categoryId) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product Not Found."));
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new RuntimeException("Category not found."));
        List<Category> productCategories = product.getCategories();
        if(!productCategories.contains(category)) {
            productCategories.add(category);
            product.setCategories(productCategories);
            product = productRepository.save(product);
        }

        return mapToProductDto(product);
    }

    @Override
    public ProductDto removeCategoryFromProduct(UUID productId, Long categoryId) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product Not Found."));
        Category category = categoryRepository.findById(categoryId).orElseThrow(() -> new RuntimeException("Category not found."));
        List<Category> productCategories = product.getCategories();

        if(productCategories.contains(category)) {
            productCategories.remove(category);
            product.setCategories(productCategories);
            product = productRepository.save(product);
        }
        return mapToProductDto(product);
    }

    @Override
    public ProductDto addReviewToProduct(UUID productId, ReviewDto reviewDto) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new RuntimeException("Product Not Found."));
        Review review = new Review();
        review.setComment(reviewDto.getComment());
        review.setRating(reviewDto.getRating());
        review.setTitle(reviewDto.getTitle());
        review.setProduct(product);
        review = reviewRepository.save(review);
        List<Review> reviews = product.getReviews();
        reviews.add(review);
        product.setReviews(reviews);
        product = productRepository.save(product);
        return mapToProductDto(product);
    }
}
