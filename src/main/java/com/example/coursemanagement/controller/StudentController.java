package com.example.coursemanagement.controller;

import com.example.coursemanagement.dto.EnrollmentResponse;
import com.example.coursemanagement.dto.PageResponse;
import com.example.coursemanagement.dto.StudentRequest;
import com.example.coursemanagement.dto.StudentResponse;
import com.example.coursemanagement.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService students;

    public StudentController(StudentService students) {
        this.students = students;
    }

    @GetMapping
    public PageResponse<StudentResponse> list(
            @PageableDefault(size = 10, sort = "id") Pageable pageable) {
        return students.getAllStudents(pageable);
    }

    @GetMapping("/{id}")
    public StudentResponse getOne(@PathVariable Long id) {
        return students.getStudentById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentResponse create(@Valid @RequestBody StudentRequest body) {
        return students.createStudent(body);
    }

    @PutMapping("/{id}")
    public StudentResponse update(@PathVariable Long id, @Valid @RequestBody StudentRequest body) {
        return students.updateStudent(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable Long id) {
        students.deleteStudent(id);
    }

    @GetMapping("/{id}/enrollments")
    public List<EnrollmentResponse> enrollments(@PathVariable Long id) {
        return students.getStudentEnrollments(id);
    }
}
