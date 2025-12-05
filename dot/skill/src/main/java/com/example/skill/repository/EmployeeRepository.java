package com.example.skill.repository;
import java.util.List;
import com.example.skill.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface SkillRepository extends JpaRepository<Skill, Long> {
    List<Skill> findAllByFirstName();
    List<Skill> findAllByLastName();

}


