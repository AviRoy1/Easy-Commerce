package com.project.easyecomm.products.controlles;

import com.project.easyecomm.products.dto.CategoryDto;
import com.project.easyecomm.products.dto.PagedResponse;
import com.project.easyecomm.products.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryDto> createCategory(@RequestBody CategoryDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.createCategory(request));
    }

    @GetMapping
    public ResponseEntity<PagedResponse<CategoryDto>> getAllCategories(@RequestParam int page, @RequestParam int size) {
        return ResponseEntity.ok(categoryService.getAllCategory(page, size));
    }

}
