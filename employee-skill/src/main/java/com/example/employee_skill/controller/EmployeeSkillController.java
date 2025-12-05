package com.example.employee_skill.controller;

import com.example.employee_skill.model.EmployeeSkillAssignmentRequest;
import com.example.employee_skill.model.EmployeeSkillDTO;
import com.example.employee_skill.service.EmployeeSkillService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employee-skills")
@RequiredArgsConstructor
public class EmployeeSkillController {

    private final EmployeeSkillService service;

    @GetMapping
    public List<EmployeeSkillDTO> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeSkillDTO> getById(@PathVariable Long id) {
        return service.getById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/assign")
    public ResponseEntity<EmployeeSkillDTO> assignSkill(
            @RequestBody EmployeeSkillAssignmentRequest request
    ) {
        System.out.printf("Call to EmployeeSkillController EmployeeId: %d, SkillId: %d\n", request.employeeId(), request.skillId());
        // Validation (e.g., @NotNull) is now handled automatically by Spring's framework.
        EmployeeSkillDTO dto = service.assignSkill(request.employeeId(), request.skillId());
        return ResponseEntity.ok(dto);
    }


    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeAssignedSkill(
            @RequestBody EmployeeSkillAssignmentRequest request
    ) {
        service.removeAssignedSkill(request.employeeId(), request.skillId());
        // Returns 204 No Content, which is standard for a successful DELETE.
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeSkill(@PathVariable Long id) {
        service.removeSkill(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/employee/{employeeId}")
    public List<EmployeeSkillDTO> getSkillsByEmployee(@PathVariable Long employeeId) {
        return service.getSkillsByEmployee(employeeId);
    }

    @GetMapping("/skill/{skillId}")
    public List<EmployeeSkillDTO> getEmployeesBySkill(@PathVariable Long skillId) {
        return service.getEmployeesBySkill(skillId);
    }


}
