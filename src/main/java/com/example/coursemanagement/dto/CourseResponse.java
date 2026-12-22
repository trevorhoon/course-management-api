package com.example.coursemanagement.dto;

import com.example.coursemanagement.entity.Course;

public record CourseResponse(
        Long id,
        String code,
        String title,
        String description,
        Integer credits,
        Integer maxCapacity,
        long enrolledCount,
        String instructor
) {
    public static CourseResponse from(Course course, long enrolledCount) {
        return new CourseResponse(
                course.getId(),
                course.getCode(),
                course.getTitle(),
                course.getDescription(),
                course.getCredits(),
                course.getMaxCapacity(),
                enrolledCount,
                course.getInstructor()
        );
    }
}
