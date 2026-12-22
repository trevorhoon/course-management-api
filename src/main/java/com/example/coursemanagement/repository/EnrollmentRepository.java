package com.example.coursemanagement.repository;

import com.example.coursemanagement.entity.Enrollment;
import com.example.coursemanagement.entity.EnrollmentStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    long countByCourseIdAndStatus(Long courseId, EnrollmentStatus status);

    @EntityGraph(attributePaths = {"student", "course"})
    List<Enrollment> findAll();

    @EntityGraph(attributePaths = {"student", "course"})
    Optional<Enrollment> findWithDetailsById(Long id);

    @EntityGraph(attributePaths = {"student", "course"})
    List<Enrollment> findByStudentId(Long studentId);

    @EntityGraph(attributePaths = {"student", "course"})
    List<Enrollment> findByCourseId(Long courseId);
}
