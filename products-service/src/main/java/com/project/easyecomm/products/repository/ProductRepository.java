package com.project.easyecomm.products.repository;

import com.project.easyecomm.products.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID> {

    @Query(value = "select p.* from products p join" +
                    " product_category pc pn pc.product_id=p.product_id join" +
                    " categories c on c.category_id=pc.category_id where c.title = :category",
            countQuery = "select count(*) from products p join" +
                        " product_category pc pn pc.product_id=p.product_id join" +
                        " categories c on c.category_id=pc.category_id where c.title = :category",
            nativeQuery = true)
    Page<Product> fetchAllProductsByCategory(String category, Pageable pageable);

}
