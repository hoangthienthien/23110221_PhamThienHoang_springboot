package vn.iostar.controller.admin;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controller trang chủ admin
 * Đặt file: src/main/java/vn/iostar/controller/admin/AdminHomeController.java
 */
@Controller
@RequestMapping("/admin")
public class AdminHomeController {

    @GetMapping("/home")
    public String index() {
        // Trả về view: WEB-INF/views/admin/home.jsp
        return "admin/home";
    }
}
