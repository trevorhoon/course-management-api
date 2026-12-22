package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.CourseRequest;
import com.example.coursemanagement.dto.CourseResponse;
import com.example.coursemanagement.dto.EnrollmentResponse;
import com.example.coursemanagement.dto.PageResponse;
import com.example.coursemanagement.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courses;

    public CourseController(CourseService courses) {
        this.courses = courses;
    }

    @GetMapping
    public PageResponse<CourseResponse> list(
            @RequestParam(required = false) String search,
            @PageableDefault(size = 10, sort = "code") Pageable pageable) {
        return courses.getAllCourses(search, pageable);
    }

    @GetMapping("/{id}")
    public CourseResponse getOne(@PathVariable Long id) {
        return courses.getCourseById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseResponse create(@Valid @RequestBody CourseRequest body) {
        return courses.createCourse(body);
    }

    @PutMapping("/{id}")
    public CourseResponse update(@PathVariable Long id, @Valid @RequestBody CourseRequest body) {
        return courses.updateCourse(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable Long id) {
        courses.deleteCourse(id);
    }

    @GetMapping("/{id}/enrollments")
    public List<EnrollmentResponse> enrollments(@PathVariable Long id) {
        return courses.getCourseEnrollments(id);
    }
}
