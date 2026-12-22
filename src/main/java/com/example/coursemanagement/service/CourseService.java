package com.example.coursemanagement.service;

import com.example.coursemanagement.dto.CourseRequest;
import com.example.coursemanagement.dto.CourseResponse;
import com.example.coursemanagement.dto.EnrollmentResponse;
import com.example.coursemanagement.dto.PageResponse;
import com.example.coursemanagement.entity.Course;
import com.example.coursemanagement.entity.EnrollmentStatus;
import com.example.coursemanagement.exception.BusinessRuleException;
import com.example.coursemanagement.exception.ResourceNotFoundException;
import com.example.coursemanagement.repository.CourseRepository;
import com.example.coursemanagement.repository.EnrollmentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CourseService {

    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public CourseService(CourseRepository courseRepository, EnrollmentRepository enrollmentRepository) {
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public PageResponse<CourseResponse> getAllCourses(String search, Pageable pageable) {
        Page<Course> courses;
        if (search != null && !search.isBlank()) {
            String term = search.trim();
            courses = courseRepository.findByTitleContainingIgnoreCaseOrCodeContainingIgnoreCase(term, term, pageable);
        } else {
            courses = courseRepository.findAll(pageable);
        }
        return PageResponse.from(courses.map(this::toResponse));
    }

    public CourseResponse getCourseById(Long id) {
        return toResponse(findCourseOrThrow(id));
    }

    @Transactional
    public CourseResponse createCourse(CourseRequest request) {
        String normalizedCode = request.code().trim().toUpperCase();
        if (courseRepository.existsByCodeIgnoreCase(normalizedCode)) {
            throw new BusinessRuleException("A course with code '" + normalizedCode + "' already exists");
        }
        Course course = new Course(
                normalizedCode,
                request.title().trim(),
                request.description() == null ? "" : request.description().trim(),
                request.credits(),
                request.maxCapacity(),
                request.instructor().trim()
        );
        return toResponse(courseRepository.save(course));
    }

    @Transactional
    public CourseResponse updateCourse(Long id, CourseRequest request) {
        Course course = findCourseOrThrow(id);
        String normalizedCode = request.code().trim().toUpperCase();
        courseRepository.findByCodeIgnoreCase(normalizedCode)
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new BusinessRuleException("Course code '" + normalizedCode + "' is already in use");
                });

        long activeEnrollments = enrollmentRepository.countByCourseIdAndStatus(id, EnrollmentStatus.ACTIVE);
        if (request.maxCapacity() < activeEnrollments) {
            throw new BusinessRuleException(
                    "Max capacity (" + request.maxCapacity() + ") cannot be less than active enrollments (" + activeEnrollments + ")"
            );
        }

        course.setCode(normalizedCode);
        course.setTitle(request.title().trim());
        course.setDescription(request.description() == null ? "" : request.description().trim());
        course.setCredits(request.credits());
        course.setMaxCapacity(request.maxCapacity());
        course.setInstructor(request.instructor().trim());
        return toResponse(courseRepository.save(course));
    }

    @Transactional
    public void deleteCourse(Long id) {
        Course course = findCourseOrThrow(id);
        courseRepository.delete(course);
    }

    public List<EnrollmentResponse> getCourseEnrollments(Long courseId) {
        findCourseOrThrow(courseId);
        return enrollmentRepository.findByCourseId(courseId).stream()
                .map(EnrollmentResponse::from)
                .toList();
    }

    private Course findCourseOrThrow(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + id));
    }

    private CourseResponse toResponse(Course course) {
        long activeCount = enrollmentRepository.countByCourseIdAndStatus(course.getId(), EnrollmentStatus.ACTIVE);
        return CourseResponse.from(course, activeCount);
    }
}
