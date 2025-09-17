package vn.iostar.service;

import vn.iostar.entity.Video;
import java.util.List;

/**
 * Service cho CRUD và tìm kiếm Video
 */
public interface VideoService {

    List<Video> findAll();

    Video save(Video entity);

    void delete(Long id);

    List<Video> search(String keyword);

    Video findById(Long id);
}
