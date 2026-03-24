package com.xuanhuystore.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.math.BigDecimal; // Dùng cho tiền tệ để tránh lỗi làm tròn

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 150)
    private String name;

    @Column(columnDefinition = "TEXT") // Kiểu dữ liệu lớn hơn cho mô tả
    private String description;

    @Column(nullable = false, precision = 10, scale = 2) // Chính xác đến 10 chữ số, 2 chữ số thập phân
    private BigDecimal price; // Giá sản phẩm

    @Column(nullable = false)
    private Integer stockQuantity; // Số lượng tồn kho

    private String imageUrl; // Đường dẫn ảnh sản phẩm

    // 4. Thiết lập Quan hệ Many-to-One
    @ManyToOne(fetch = FetchType.LAZY) // Nhiều sản phẩm thuộc về một danh mục
    @JoinColumn(name = "category_id", nullable = false) // Tên cột khóa ngoại trong bảng 'products'
    private Category category; // Liên kết với Entity Category
}