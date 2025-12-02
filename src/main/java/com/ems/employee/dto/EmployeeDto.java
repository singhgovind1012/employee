package com.ems.employee.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

@JsonIgnoreProperties(ignoreUnknown = false)
public record EmployeeDto(
        Long id,

        @NotBlank(message = "Name is required")
        @Size(min = 3, max = 100, message = "Name must be between 3 and 100 characters")
        String name,

        @NotBlank(message = "Department is required")
        @Size(min = 2, max = 50, message = "Department must be between 2 and 50 characters")
        String department,

        @PositiveOrZero(message = "Salary must be zero or positive")
        double salary
) {
}
