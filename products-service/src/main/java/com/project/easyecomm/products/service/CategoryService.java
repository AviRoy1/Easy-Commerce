package com.project.easyecomm.products.service;

import com.project.easyecomm.products.dto.CategoryDto;
import com.project.easyecomm.products.dto.PagedResponse;
import com.project.easyecomm.products.entity.Category;
import org.springframework.stereotype.Service;

@Service
public interface CategoryService {

    CategoryDto createCategory(CategoryDto categoryDto);

    PagedResponse<CategoryDto> getAllCategory(int page, int size);

}
