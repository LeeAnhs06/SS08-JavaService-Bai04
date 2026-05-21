package org.example.ss08javaservicebai04.repository;

import org.example.ss08javaservicebai04.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}

