package com.example.habit_friction_lab.metricvalue;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MetricValueRepository extends JpaRepository<MetricValue, Long> {
    List<MetricValue> findByJournalEntryId(Long journalEntryId);

    List<MetricValue> findByMetricId(Long metricId);

    boolean existsByJournalEntryIdAndMetricId(
            Long journalEntryId,
            Long metricId);
}
