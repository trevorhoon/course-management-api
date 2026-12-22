package com.example.coursemanagement.dto;

import com.example.coursemanagement.entity.EnrollmentStatus;
import jakarta.validation.constraints.Pattern;

public record EnrollmentUpdateRequest(
        EnrollmentStatus status,

        @Pattern(
                regexp = "^(A\\+?|A-|B\\+?|B-|C\\+?|C-|D\\+?|D-|F)$",
                message = "Grade must be a valid letter grade (e.g. A, A-, B+, C, F)"
        )
        String grade
) {
}
