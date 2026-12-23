package me.geetprince.YourCourse.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import me.geetprince.YourCourse.model.Course;
import org.springframework.beans.factory.annotation.Value;
import me.geetprince.YourCourse.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
@RequiredArgsConstructor
public class CourseService {
    private static final Pattern YOUTUBE_URL_PATTERN = Pattern.compile(
            "(?:youtube\\.com/(?:watch\\?v=|embed/|live/|shorts/)|youtu\\.be/)([a-zA-Z0-9_-]{11})"
    );

    private final CourseRepository courseRepository;
    private final RestClient restClient = RestClient.create();

    @Value("${youtube.api.key}")
    private String youtubeApiKey;

    @Transactional
    public Course createOrGetCourse(String youtubeUrl) {
        String videoId = extractVideoId(youtubeUrl);

        return courseRepository.findByYoutubeVideoId(videoId)
                .orElseGet(() -> fetchAndSaveCourse(videoId));
    }
    private String extractVideoId(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("YouTube URL cannot be empty");
        }

        Matcher matcher = YOUTUBE_URL_PATTERN.matcher(url.trim());
        if (matcher.find()) {
            return matcher.group(1);
        }

        throw new IllegalArgumentException("Invalid YouTube URL: " + url);

    }
    private Course fetchAndSaveCourse(String videoId) {
        throw new UnsupportedOperationException("YouTube API fetch not implemented yet");
    }

}
