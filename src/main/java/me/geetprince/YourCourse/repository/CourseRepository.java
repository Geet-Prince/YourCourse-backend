package me.geetprince.YourCourse.repository;

import me.geetprince.YourCourse.model.Course;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Optional<Course> findByYoutubeVideoId(String youtubeVideoId);
}
