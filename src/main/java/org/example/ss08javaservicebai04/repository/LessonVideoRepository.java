package org.example.ss08javaservicebai04.repository;

import org.example.ss08javaservicebai04.entity.LessonVideo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonVideoRepository extends JpaRepository<LessonVideo, Long> {
}

