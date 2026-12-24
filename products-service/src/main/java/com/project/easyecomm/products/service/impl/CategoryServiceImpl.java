package com.project.easyecomm.products.service.impl;

import com.project.easyecomm.products.dto.CategoryDto;
import com.project.easyecomm.products.dto.PagedResponse;
import com.project.easyecomm.products.entity.Category;
import com.project.easyecomm.products.repository.CategoryRepository;
import com.project.easyecomm.products.service.CategoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
@Slf4j
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        Optional<Category> existingCategory = categoryRepository.findByTitle(categoryDto.getTitle());
        if(existingCategory.isPresent())
            throw new RuntimeException("Category with this title already present");

        Category category = new Category();
        category.setTitle(categoryDto.getTitle());
        category = categoryRepository.save(category);

        return mapToCategoryDto(category);
    }

    private CategoryDto mapToCategoryDto(Category category) {
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(category.getId());
        categoryDto.setTitle(category.getTitle());
        return categoryDto;
    }

    @Override
    public PagedResponse<CategoryDto> getAllCategory(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Category> categoriePage = categoryRepository.findAll(pageable);
        return toPageResponse(categoriePage.map(this::mapToCategoryDto));
    }

    private PagedResponse<CategoryDto> toPageResponse(Page<CategoryDto> page) {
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

}
