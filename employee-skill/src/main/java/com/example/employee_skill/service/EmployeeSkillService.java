package com.example.employee_skill.service;

import com.example.employee_skill.model.EmployeeSkillDTO;

import java.util.List;
import java.util.Optional;

public interface EmployeeSkillService {

    List<EmployeeSkillDTO> getAll();

    Optional<EmployeeSkillDTO> getById(Long id);

    EmployeeSkillDTO assignSkill(Long employeeId, Long skillId);

    public void removeAssignedSkill(Long employeeId, Long skillId);

    void removeSkill(Long id);

    List<EmployeeSkillDTO> getSkillsByEmployee(Long employeeId);

    List<EmployeeSkillDTO> getEmployeesBySkill(Long skillId);

}
