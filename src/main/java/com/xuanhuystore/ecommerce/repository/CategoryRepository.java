package com.xuanhuystore.ecommerce.repository;

import com.xuanhuystore.ecommerce.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Đánh dấu đây là một Spring Bean để quản lý dữ liệu
public interface CategoryRepository extends JpaRepository<Category, Long> {
    // JpaRepository cung cấp sẵn các hàm CRUD cơ bản (save, findById, findAll, delete,...)
    // Bạn có thể thêm các phương thức tìm kiếm tùy chỉnh ở đây nếu cần, ví dụ:
    // Category findByName(String name);
}