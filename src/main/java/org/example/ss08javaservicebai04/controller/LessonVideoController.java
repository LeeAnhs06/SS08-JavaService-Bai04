package org.example.ss08javaservicebai04.controller;

import jakarta.validation.constraints.Min;
import org.example.ss08javaservicebai04.dto.VideoResponse;
import org.example.ss08javaservicebai04.service.LessonVideoService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lessons")
@Validated
public class LessonVideoController {

    private final LessonVideoService lessonVideoService;

    public LessonVideoController(LessonVideoService lessonVideoService) {
        this.lessonVideoService = lessonVideoService;
    }

    @GetMapping("/watch")
    public ResponseEntity<VideoResponse> watchLesson(
            @RequestParam @Min(value = 1, message = "Lesson ID must be greater than 0") Long lessonId,
            @RequestHeader("X-User") String userId) {

        VideoResponse response = lessonVideoService.watchLesson(lessonId, userId);
        return ResponseEntity.ok(response);
    }
}

