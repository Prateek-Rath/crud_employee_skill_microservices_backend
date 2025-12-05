package com.example.employee_skill.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record SkillDTO(Long id, @JsonProperty("name") String skillName, String category) {}

//because in skill service SkillDTO we called it name...
