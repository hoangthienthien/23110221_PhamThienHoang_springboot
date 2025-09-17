package vn.iostar.controller;

import vn.iostar.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controller đăng nhập/đăng xuất Web
 * File: src/main/java/vn/iostar/controller/web/LoginController.java
 */
@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    // Form login
    @GetMapping("/login")
    public String form() {
        return "web/login"; // WEB-INF/views/web/login.jsp
    }

    // Xử lý đăng nhập
    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session,
                        RedirectAttributes ra) {

        return userService.login(username, password)
                .map(u -> {
                    session.setAttribute("account", u);
                    // Kiểm tra role
                    return "ADMIN".equalsIgnoreCase(u.getRole())
                            ? "redirect:/admin/categories/list"
                            : "redirect:/";
                })
                .orElseGet(() -> {
                    ra.addFlashAttribute("error", "Sai tài khoản hoặc mật khẩu");
                    return "redirect:/login";
                });
    }

    // Đăng xuất
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
