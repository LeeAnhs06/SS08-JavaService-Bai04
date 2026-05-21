package org.example.ss08javaservicebai04.repository;

import org.example.ss08javaservicebai04.entity.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseRepository extends JpaRepository<Purchase, Long> {
    boolean existsByUserIdAndCourseId(String userId, Long courseId);
}

