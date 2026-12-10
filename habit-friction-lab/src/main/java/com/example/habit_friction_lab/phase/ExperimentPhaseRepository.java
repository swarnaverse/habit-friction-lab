package com.example.habit_friction_lab.phase;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ExperimentPhaseRepository extends JpaRepository<ExperimentPhase, Long> {
    public List<ExperimentPhase> findByExperimentId(Long experimentId);
}
