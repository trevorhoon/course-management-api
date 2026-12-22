package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.EnrollmentRequest;
import com.example.coursemanagement.dto.EnrollmentResponse;
import com.example.coursemanagement.dto.EnrollmentUpdateRequest;
import com.example.coursemanagement.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollments;

    public EnrollmentController(EnrollmentService enrollments) {
        this.enrollments = enrollments;
    }

    @GetMapping
    public List<EnrollmentResponse> list() {
        return enrollments.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public EnrollmentResponse getOne(@PathVariable Long id) {
        return enrollments.getEnrollmentById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public EnrollmentResponse enroll(@Valid @RequestBody EnrollmentRequest body) {
        return enrollments.enrollStudent(body);
    }

    @PatchMapping("/{id}")
    public EnrollmentResponse update(
            @PathVariable Long id,
            @Valid @RequestBody EnrollmentUpdateRequest body) {
        return enrollments.updateEnrollment(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable Long id) {
        enrollments.deleteEnrollment(id);
    }
}
