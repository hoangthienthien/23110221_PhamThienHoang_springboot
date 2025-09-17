package vn.iostar.service;

import vn.iostar.entity.Category;
import vn.iostar.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Triển khai các chức năng CRUD cho Category
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository repo;

    @Override
    public List<Category> findAll() {
        return repo.findAll();
    }

    @Override
    public Category save(Category entity) {
        return repo.save(entity);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Category> search(String keyword) {
        return repo.findByNameContaining(keyword);
    }

    @Override
    public Category findById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
