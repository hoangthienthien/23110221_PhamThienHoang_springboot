package vn.iostar.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import vn.iostar.entity.Category;
import vn.iostar.service.CategoryService;

import java.util.List;

/**
 * Controller CRUD + Tìm kiếm cho Category (Admin)
 * Đặt file: src/main/java/vn/iostar/controller/admin/CategoryController.java
 */
@Controller
@RequestMapping("/admin/categories")
public class CategoryController {

    @Autowired
    private CategoryService service;

    // Hiển thị danh sách và tìm kiếm
    @GetMapping("/list")
    public String list(@RequestParam(value = "keyword", required = false) String keyword,
                       Model model) {

        List<Category> categories;
        if (keyword != null && !keyword.isEmpty()) {
            categories = service.search(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            categories = service.findAll();
        }

        model.addAttribute("categories", categories);
        return "admin/categories/list";
    }

    // Form thêm mới
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("category", new Category());
        return "admin/categories/add";
    }

    // Form chỉnh sửa
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        Category cat = service.findById(id);
        if (cat == null) {
            return "redirect:/admin/categories/list";
        }
        model.addAttribute("category", cat);
        return "admin/categories/add";
    }

    // Lưu (thêm mới hoặc cập nhật)
    @PostMapping("/save")
    public String save(@ModelAttribute Category category, RedirectAttributes redirect) {
        service.save(category);
        redirect.addFlashAttribute("message", "Lưu thành công!");
        return "redirect:/admin/categories/list";
    }

    // Xóa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes redirect) {
        service.delete(id);
        redirect.addFlashAttribute("message", "Xoá thành công!");
        return "redirect:/admin/categories/list";
    }
}
