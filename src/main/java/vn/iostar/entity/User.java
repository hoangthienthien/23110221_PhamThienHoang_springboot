package vn.iostar.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "User")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;             // Khóa chính

    @Column(nullable = false, unique = true, length = 50)
    private String username;     // Tên đăng nhập

    @Column(nullable = false, length = 100)
    private String password;     // Mật khẩu

    @Column(nullable = false, length = 50)
    private String role;         // Vai trò: ADMIN / USER

    @Column(length = 100)
    private String fullName;     // Tên đầy đủ

    @Column(length = 100)
    private String email;        // Email
}
