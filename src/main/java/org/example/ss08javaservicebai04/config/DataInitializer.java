package org.example.ss08javaservicebai04.config;

import org.example.ss08javaservicebai04.entity.Course;
import org.example.ss08javaservicebai04.entity.LessonVideo;
import org.example.ss08javaservicebai04.entity.Purchase;
import org.example.ss08javaservicebai04.repository.CourseRepository;
import org.example.ss08javaservicebai04.repository.LessonVideoRepository;
import org.example.ss08javaservicebai04.repository.PurchaseRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initializeData(CourseRepository courseRepository,
                                           LessonVideoRepository lessonVideoRepository,
                                           PurchaseRepository purchaseRepository) {
        return args -> {
            // Create courses
            Course course1 = new Course(null, "Java Spring Boot Fundamentals");
            Course course2 = new Course(null, "Advanced React.js");
            Course course3 = new Course(null, "Cloud Computing with AWS");

            course1 = courseRepository.save(course1);
            course2 = courseRepository.save(course2);
            course3 = courseRepository.save(course3);

            // Create lesson videos
            LessonVideo video1 = new LessonVideo(null, course1.getId(), "https://example.com/video/spring-boot-1.mp4", true);
            LessonVideo video2 = new LessonVideo(null, course1.getId(), "https://example.com/video/spring-boot-2.mp4", false);
            LessonVideo video3 = new LessonVideo(null, course2.getId(), "https://example.com/video/react-1.mp4", false);
            LessonVideo video4 = new LessonVideo(null, course3.getId(), "https://example.com/video/aws-1.mp4", true);

            lessonVideoRepository.save(video1);
            lessonVideoRepository.save(video2);
            lessonVideoRepository.save(video3);
            lessonVideoRepository.save(video4);

            // Create purchases (user1 purchased course1)
            Purchase purchase1 = new Purchase(null, "user1", course1.getId());
            Purchase purchase2 = new Purchase(null, "user1", course3.getId());
            Purchase purchase3 = new Purchase(null, "user2", course2.getId());

            purchaseRepository.save(purchase1);
            purchaseRepository.save(purchase2);
            purchaseRepository.save(purchase3);

            System.out.println("=== Database initialized with sample data ===");
        };
    }
}

