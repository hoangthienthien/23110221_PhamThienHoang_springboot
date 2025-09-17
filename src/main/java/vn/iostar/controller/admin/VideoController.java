package vn.iostar.controller.admin;

import vn.iostar.entity.Video;
import vn.iostar.service.VideoService;
import vn.iostar.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * Controller CRUD + Tìm kiếm cho Video (Admin)
 * File: src/main/java/vn/iostar/controller/admin/VideoController.java
 */
@Controller
@RequestMapping("/admin/videos")
public class VideoController {

    @Autowired
    private VideoService videoService;

    @Autowired
    private CategoryService categoryService;

    // Hiển thị danh sách và tìm kiếm
    @GetMapping("/list")
    public String list(@RequestParam(value = "keyword", required = false) String keyword,
                       Model model) {

        List<Video> videos;
        if (keyword != null && !keyword.isEmpty()) {
            videos = videoService.search(keyword);
            model.addAttribute("keyword", keyword);
        } else {
            videos = videoService.findAll();
        }

        model.addAttribute("videos", videos);
        return "admin/videos/list";
    }

    // Form thêm mới
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("video", new Video());
        model.addAttribute("categories", categoryService.findAll());
        return "admin/videos/add";
    }

    // Form chỉnh sửa
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        Video video = videoService.findById(id);
        if (video == null) {
            return "redirect:/admin/videos/list";
        }
        model.addAttribute("video", video);
        model.addAttribute("categories", categoryService.findAll());
        return "admin/videos/add";
    }

    // Lưu (thêm mới hoặc cập nhật)
    @PostMapping("/save")
    public String save(@ModelAttribute Video video, RedirectAttributes ra) {
        videoService.save(video);
        ra.addFlashAttribute("message", "Lưu Video thành công!");
        return "redirect:/admin/videos/list";
    }

    // Xóa
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes ra) {
        videoService.delete(id);
        ra.addFlashAttribute("message", "Xoá Video thành công!");
        return "redirect:/admin/videos/list";
    }
}
