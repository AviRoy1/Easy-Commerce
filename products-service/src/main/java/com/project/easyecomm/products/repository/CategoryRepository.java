package com.project.easyecomm.products.repository;

import com.project.easyecomm.products.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    Optional<Category> findByTitle(String title);

    @Query(value = "select * from categories where category_id in ( :categoryIds )", nativeQuery = true)
    List<Category> findByIds(List<Long> categoryIds);
}
