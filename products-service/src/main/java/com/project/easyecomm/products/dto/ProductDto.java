package com.project.easyecomm.products.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProductDto {
    private UUID id;
    private String title;
    private BigDecimal price;
    private String shortDesc;
    private String longDesc;
    private Integer discount;
    private Boolean live=false;
    List<String> images;
    List<CategoryDto> categories;
    List<ReviewDto> reviews;
}
