package com.xuanhuystore.ecommerce.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Entity // 1. Đánh dấu đây là một JPA Entity, tương ứng với một bảng trong Database
@Table(name = "categories") // Đặt tên bảng là 'categories'
@Data // Lombok: Tự động tạo Getter, Setter, toString, equals, hashCode
@NoArgsConstructor // Lombok: Tự động tạo constructor không tham số
@AllArgsConstructor // Lombok: Tự động tạo constructor với tất cả các tham số
public class Category {

    @Id // Đánh dấu là khóa chính (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Khóa tự tăng (Auto Increment)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String name; // Tên danh mục (ví dụ: Áo phông, Quần Jeans)

 // Mô tả danh mục (tùy chọn)

    // Quan hệ 1-nhiều: Một Category có nhiều Product
    // Sử dụng mappedBy để chỉ ra trường liên kết ở Entity Product
    // @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    // private Set<Product> products = new HashSet<>();
    // Tạm thời bỏ qua phần này để đơn giản hóa. Sẽ thêm sau.
}