package com.example.coursemanagement.service;

import com.example.coursemanagement.dto.EnrollmentResponse;
import com.example.coursemanagement.dto.PageResponse;
import com.example.coursemanagement.dto.StudentRequest;
import com.example.coursemanagement.dto.StudentResponse;
import com.example.coursemanagement.entity.Student;
import com.example.coursemanagement.exception.BusinessRuleException;
import com.example.coursemanagement.exception.ResourceNotFoundException;
import com.example.coursemanagement.repository.EnrollmentRepository;
import com.example.coursemanagement.repository.StudentRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class StudentService {

    private final StudentRepository studentRepository;
    private final EnrollmentRepository enrollmentRepository;

    public StudentService(StudentRepository studentRepository, EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    public PageResponse<StudentResponse> getAllStudents(Pageable pageable) {
        Page<StudentResponse> page = studentRepository.findAll(pageable).map(StudentResponse::from);
        return PageResponse.from(page);
    }

    public StudentResponse getStudentById(Long id) {
        return StudentResponse.from(findStudentOrThrow(id));
    }

    @Transactional
    public StudentResponse createStudent(StudentRequest request) {
        String normalizedEmail = request.email().trim().toLowerCase();
        if (studentRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new BusinessRuleException("A student with email '" + normalizedEmail + "' already exists");
        }
        Student student = new Student(
                request.firstName().trim(),
                request.lastName().trim(),
                normalizedEmail,
                request.major().trim()
        );
        return StudentResponse.from(studentRepository.save(student));
    }

    @Transactional
    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = findStudentOrThrow(id);
        String normalizedEmail = request.email().trim().toLowerCase();
        studentRepository.findByEmailIgnoreCase(normalizedEmail)
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new BusinessRuleException("Email '" + normalizedEmail + "' is already used by another student");
                });

        student.setFirstName(request.firstName().trim());
        student.setLastName(request.lastName().trim());
        student.setEmail(normalizedEmail);
        student.setMajor(request.major().trim());
        return StudentResponse.from(studentRepository.save(student));
    }

    @Transactional
    public void deleteStudent(Long id) {
        Student student = findStudentOrThrow(id);
        studentRepository.delete(student);
    }

    public List<EnrollmentResponse> getStudentEnrollments(Long studentId) {
        findStudentOrThrow(studentId);
        return enrollmentRepository.findByStudentId(studentId).stream()
                .map(EnrollmentResponse::from)
                .toList();
    }

    private Student findStudentOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));
    }
}
