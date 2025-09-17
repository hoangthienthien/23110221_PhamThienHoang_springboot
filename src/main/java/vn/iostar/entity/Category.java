package vn.iostar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Category")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;            // Khóa chính

    @Column(nullable = false, unique = true, length = 100)
    private String name;        // Tên category

    @Column(length = 255)
    private String description; // Mô tả category
}
