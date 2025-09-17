package vn.iostar.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controller trang chủ Web
 * File: src/main/java/vn/iostar/controller/web/HomeController.java
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String index() {
        // Trả về view: WEB-INF/views/web/home.jsp
        return "web/home";
    }
}
