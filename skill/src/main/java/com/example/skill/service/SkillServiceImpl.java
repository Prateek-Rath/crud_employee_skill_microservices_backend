package com.example.skill.service;


import com.example.skill.model.Skill;
import com.example.skill.model.SkillDTO;
import com.example.skill.repository.SkillRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class SkillServiceImpl implements SkillService {

    private final SkillRepository skillRepository;

    public SkillServiceImpl(SkillRepository skillRepository) {
        this.skillRepository = skillRepository;
    }

    @Override
    public List<SkillDTO> getAllSkills() {
        return skillRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }


    @Override
    public Optional<SkillDTO> getSkillById(Long id) {
        System.out.printf("Call to SkillServiceImpl to get skill with Id id %d\n", id);
        return skillRepository.findById(id).map(this::convertToDTO);
    }

    @Override
    public SkillDTO saveSkill(SkillDTO skillDTO) {
        Skill skill = convertToEntity(skillDTO);
        Skill savedSkill = skillRepository.save(skill);
        return convertToDTO(savedSkill);
    }

    @Override
    public SkillDTO updateSkill(Long id, SkillDTO skillDTO) {
        Skill skill = skillRepository.findById(id).orElseThrow();
        skill.setName(skillDTO.name());
        skill.setCategory(skillDTO.category());
        Skill updatedSkill = skillRepository.save(skill);
        return convertToDTO(updatedSkill);
    }

    @Override
    public void deleteSkill(Long id) {
        skillRepository.deleteById(id);
    }

    // Conversion methods between DTO and Entity
    private SkillDTO convertToDTO(Skill skill) {
        return new SkillDTO(skill.getId(), skill.getName(), skill.getCategory());
    }

    private Skill convertToEntity(SkillDTO skillDTO) {
        Skill skill = new Skill();
        skill.setName(skillDTO.name());
        skill.setCategory(skillDTO.category());
        return skill;
    }
}