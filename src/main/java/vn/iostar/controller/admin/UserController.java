package vn.iostar.controller.admin;

import vn.iostar.entity.User;
import vn.iostar.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller CRUD + Tìm kiếm cho User (Admin)
 * File: src/main/java/vn/iostar/controller/admin/UserController.java
 */
@Controller
@RequestMapping("/admin/users")
public class UserController {

    @Autowired
    private UserService service;

    // Hiển thị danh sách và tìm kiếm
    @GetMapping("/list")
    public String list(@RequestParam(value = "keyword", required = false) String keyword,
                       Model model) {

        List<User> users;
        if (keyword != null && !keyword.isEmpty()) {
            users = service.search(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            users = service.findAll();
        }

        model.addAttribute("users", users);
        return "admin/users/list";
    }

    // Form thêm mới
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("user", new User());
        return "admin/users/add";
    }

    // Form chỉnh sửa
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        User user = service.findById(id);
        if (user == null) {
            return "redirect:/admin/users/list";
        }
        model.addAttribute("user", user);
        return "admin/users/add";
    }

    // Lưu (thêm mới hoặc cập nhật)
    @PostMapping("/save")
    public String save(@ModelAttribute User user, RedirectAttributes ra) {
        service.save(user);
        ra.addFlashAttribute("message", "Lưu User thành công!");
        return "redirect:/admin/users/list";
    }

    // Xóa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes ra) {
        service.delete(id);
        ra.addFlashAttribute("message", "Xoá User thành công!");
        return "redirect:/admin/users/list";
    }
}
