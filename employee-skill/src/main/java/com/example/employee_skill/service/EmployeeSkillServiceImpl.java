package com.example.employee_skill.service;

import com.example.employee_skill.model.EmployeeSkill;
import com.example.employee_skill.model.EmployeeSkillDTO;
import com.example.employee_skill.repository.EmployeeSkillRepository;
import com.example.employee_skill.model.EmployeeDTO;
import com.example.employee_skill.model.SkillDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeSkillServiceImpl implements EmployeeSkillService {

    private final EmployeeSkillRepository repository;
    private final RestTemplate restTemplate;

    // Use Eureka service IDs for discovery
    private final String USER_SERVICE_URL="http://employee/api/employees";
    private final String SKILL_SERVICE_URL="http://skill/api/skills";

    @Override
    public List<EmployeeSkillDTO> getAll() {
        return repository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<EmployeeSkillDTO> getById(Long id) {
        return repository.findById(id).map(this::toDTO);
    }

    @Override
    public EmployeeSkillDTO assignSkill(Long employeeId, Long skillId) {
        // Check if this skill is already assigned
        System.out.printf("Call to EmployeeSkillServiceImpl %d - %d\n", employeeId, skillId);
        Optional<EmployeeSkill> existing = repository.findByEmployeeIdAndSkillId(employeeId, skillId);
        EmployeeSkill saved;

        if (existing.isPresent()) {
            // Skill already assigned, just use the existing one
            saved = existing.get();
        } else {
            // Otherwise, create a new assignment
            EmployeeSkill es = new EmployeeSkill();
            es.setEmployeeId(employeeId);
            es.setSkillId(skillId);
            saved = repository.save(es);
        }

        return toDTO(saved);
    }


    @Override
    public void removeAssignedSkill(Long employeeId, Long skillId) {
        // Assuming the repository has a method to find the link by both IDs.
        Optional<EmployeeSkill> link = repository.findByEmployeeIdAndSkillId(employeeId, skillId);

        if (link.isPresent()) {
            repository.delete(link.get());
        }
        // If not found, a standard REST practice is to return 204 (No Content) anyway
        // because the desired state (skill is not assigned) is achieved.
    }

    @Override
    public void removeSkill(Long id) {
        repository.deleteById(id);
    }

    @Override
    public List<EmployeeSkillDTO> getSkillsByEmployee(Long employeeId) {
        return repository.findByEmployeeId(employeeId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<EmployeeSkillDTO> getEmployeesBySkill(Long skillId) {
        return repository.findBySkillId(skillId).stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }


    private EmployeeSkillDTO toDTO(EmployeeSkill es) {
        // Call UserService
        System.out.printf("Call to get the dto %d - %d\n", es.getEmployeeId(), es.getSkillId());
        EmployeeDTO employee = restTemplate.getForObject(
                USER_SERVICE_URL + "/" + es.getEmployeeId(), EmployeeDTO.class);

        // Call SkillService
        SkillDTO skill = restTemplate.getForObject(
                SKILL_SERVICE_URL + "/" + es.getSkillId(), SkillDTO.class);

        return new EmployeeSkillDTO(
                es.getId(),
                es.getEmployeeId(),
                es.getSkillId(),
                employee != null ? employee.firstName() : null,
                employee != null ? employee.lastName() : null,
                employee != null ? employee.email() : null,
                skill != null ? skill.skillName() : null,
                skill != null ? skill.category() : null
        );
    }
}