package com.java.ocp.simulator.ocp.simulator.repository;

import com.java.ocp.simulator.ocp.simulator.model.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

public interface QuestionRepository extends JpaRepository<Question, Long> {
}
