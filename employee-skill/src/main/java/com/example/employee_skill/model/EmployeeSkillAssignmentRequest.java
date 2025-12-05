package com.example.employee_skill.model;

import jakarta.validation.constraints.NotNull;


/**
 * Request DTO used for the POST /assign request body.
 * Defines the required fields for assigning a skill to an employee.
 */
public record EmployeeSkillAssignmentRequest(
        @NotNull(message = "Employee ID is mandatory") Long employeeId,
        @NotNull(message = "Skill ID is mandatory") Long skillId
) {
}