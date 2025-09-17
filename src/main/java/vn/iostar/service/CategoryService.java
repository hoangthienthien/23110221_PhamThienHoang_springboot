package vn.iostar.service;

import vn.iostar.entity.Category;
import java.util.List;

/**
 * Service cho Category – khai báo các chức năng CRUD + tìm kiếm
 */
public interface CategoryService {

    // Lấy toàn bộ danh mục
    List<Category> findAll();

    // Lưu hoặc cập nhật
    Category save(Category entity);

    // Xoá theo ID
    void delete(Long id);

    // Tìm kiếm theo từ khoá (theo tên danh mục)
    List<Category> search(String keyword);

    // Tìm theo ID
    Category findById(Long id);
}
