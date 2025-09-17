package vn.iostar.service;

import vn.iostar.entity.Video;
import vn.iostar.repository.VideoRepository;
import vn.iostar.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    private VideoRepository repo;

    @Override
    public List<Video> findAll() {
        return repo.findAll();
    }

    @Override
    public Video save(Video entity) {
        return repo.save(entity);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }

    @Override
    public List<Video> search(String keyword) {
        return repo.findByNameContaining(keyword);
    }

    @Override
    public Video findById(Long id) {
        return repo.findById(id).orElse(null);
    }
}
