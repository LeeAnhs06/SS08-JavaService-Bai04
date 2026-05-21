package org.example.ss08javaservicebai04.service;

import org.example.ss08javaservicebai04.dto.VideoResponse;
import org.example.ss08javaservicebai04.entity.LessonVideo;
import org.example.ss08javaservicebai04.exception.AccessDeniedException;
import org.example.ss08javaservicebai04.exception.ResourceNotFoundException;
import org.example.ss08javaservicebai04.repository.LessonVideoRepository;
import org.example.ss08javaservicebai04.repository.PurchaseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LessonVideoService {

    private final LessonVideoRepository lessonVideoRepository;
    private final PurchaseRepository purchaseRepository;

    public LessonVideoService(LessonVideoRepository lessonVideoRepository,
                            PurchaseRepository purchaseRepository) {
        this.lessonVideoRepository = lessonVideoRepository;
        this.purchaseRepository = purchaseRepository;
    }

    @Transactional(readOnly = true)
    public VideoResponse watchLesson(Long lessonId, String userId) {
        // Check if video exists
        LessonVideo video = lessonVideoRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found with ID: " + lessonId));

        // If video is not free, check if user has purchased the course
        if (!video.getIsFree()) {
            boolean hasPurchased = purchaseRepository.existsByUserIdAndCourseId(userId, video.getCourseId());
            if (!hasPurchased) {
                throw new AccessDeniedException("You have not purchased this course yet.");
            }
        }

        return new VideoResponse(video.getVideoUrl(), "Video access granted");
    }
}

