package vn.iostar.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import vn.iostar.entity.Video;

@Repository
public interface VideoRepository extends JpaRepository<Video, Long> {

    // Nếu entity dùng field 'name' thay cho 'title'
    List<Video> findByNameContaining(String keyword);

}
