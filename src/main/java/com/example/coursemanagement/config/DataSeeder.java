package com.example.coursemanagement.config;

import com.example.coursemanagement.entity.Course;
import com.example.coursemanagement.entity.Enrollment;
import com.example.coursemanagement.entity.Student;
import com.example.coursemanagement.repository.CourseRepository;
import com.example.coursemanagement.repository.EnrollmentRepository;
import com.example.coursemanagement.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("!test")
public class DataSeeder implements CommandLineRunner {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public DataSeeder(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            EnrollmentRepository enrollmentRepository
    ) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Override
    public void run(String... args) {
        if (studentRepository.count() > 0 || courseRepository.count() > 0) {
            return;
        }

        Student s1 = studentRepository.save(new Student("Aung", "Kyaw", "aung.kyaw@university.edu", "Computer Science"));
        Student s2 = studentRepository.save(new Student("Su", "Myat", "su.myat@university.edu", "Software Engineering"));
        Student s3 = studentRepository.save(new Student("Min", "Htet", "min.htet@university.edu", "Information Systems"));

        Course c1 = courseRepository.save(new Course(
                "CS101", "Introduction to Java", "Core Java syntax, OOP, and collections.", 3, 30, "Dr. Lin"
        ));
        Course c2 = courseRepository.save(new Course(
                "CS205", "Backend Engineering with Spring Boot", "REST APIs, JPA, validation, and testing.", 4, 25, "Prof. Thida"
        ));
        Course c3 = courseRepository.save(new Course(
                "DB110", "Relational Databases", "SQL queries, normalization, and indexing.", 3, 2, "Dr. Zaw"
        ));

        enrollmentRepository.saveAll(List.of(
                new Enrollment(s1, c1),
                new Enrollment(s1, c2),
                new Enrollment(s2, c2),
                new Enrollment(s3, c3)
        ));
    }
}
