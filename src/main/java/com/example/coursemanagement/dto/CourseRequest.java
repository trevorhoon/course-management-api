package com.example.coursemanagement.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CourseRequest(
        @NotBlank(message = "Course code is required")
        @Size(max = 20, message = "Course code must be at most 20 characters")
        String code,

        @NotBlank(message = "Course title is required")
        @Size(max = 150, message = "Course title must be at most 150 characters")
        String title,

        @Size(max = 500, message = "Description must be at most 500 characters")
        String description,

        @NotNull(message = "Credits are required")
        @Min(value = 1, message = "Credits must be at least 1")
        @Max(value = 6, message = "Credits must be at most 6")
        Integer credits,

        @NotNull(message = "Max capacity is required")
        @Min(value = 1, message = "Max capacity must be at least 1")
        @Max(value = 500, message = "Max capacity must be at most 500")
        Integer maxCapacity,

        @NotBlank(message = "Instructor is required")
        @Size(max = 100, message = "Instructor must be at most 100 characters")
        String instructor
) {
}
