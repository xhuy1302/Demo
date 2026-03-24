package com.xuanhuystore.ecommerce.repository;

import com.xuanhuystore.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // Thêm các phương thức tùy chỉnh phổ biến cho E-commerce, ví dụ:
    // List<Product> findByCategoryName(String categoryName);
    // List<Product> findByNameContaining(String name);
}