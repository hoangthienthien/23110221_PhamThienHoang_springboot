package vn.iostar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Video")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Video {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;             // Khóa chính

    @Column(nullable = false, length = 150)
    private String title;        // Tiêu đề video

    @Column(length = 255)
    private String description;  // Mô tả

    @Column(length = 255)
    private String url;          // Link hoặc đường dẫn video

    @Column(length = 255)
    private String thumbnail;    // Hình đại diện

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;   // Thuộc category
}
