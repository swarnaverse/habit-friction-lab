package com.example.habit_friction_lab.metric;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MetricRepository extends JpaRepository<Metric, Long> {
    List<Metric> findByExperimentId(Long experimentId);
}
