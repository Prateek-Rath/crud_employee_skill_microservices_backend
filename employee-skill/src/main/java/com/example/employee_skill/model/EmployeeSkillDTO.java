package com.example.employee_skill.model;

public record EmployeeSkillDTO(Long id,
                               Long employeeId,
                               Long skillId,
                               String firstName,
                               String lastName,
                               String email,
                               String skillName,
                               String category
)
{}





