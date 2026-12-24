package com.project.easyecomm.products.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
    private UUID id;
    private String name;
    private BigDecimal price;
    private String shortDesc;
    private String longDesc;
    private Integer discount;
    private Boolean live=false;
    List<String> images;
    List<CategoryDto> categories;
    List<ReviewDto> reviews;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
