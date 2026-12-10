
package com.example.habit_friction_lab.metricvalue;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.habit_friction_lab.journal.JournalEntry;
import com.example.habit_friction_lab.journal.JournalEntryRepository;
import com.example.habit_friction_lab.journal.exception.JournalEntryNotFoundException;
import com.example.habit_friction_lab.metric.Metric;
import com.example.habit_friction_lab.metric.MetricRepository;
import com.example.habit_friction_lab.metric.exception.MetricNotFoundException;
import com.example.habit_friction_lab.metricvalue.dto.MetricValueRequest;
import com.example.habit_friction_lab.metricvalue.dto.MetricValueResponse;
import com.example.habit_friction_lab.metricvalue.exception.DuplicateMetricValueException;
import com.example.habit_friction_lab.metricvalue.exception.MetricValueNotFoundException;

@Service
public class MetricValueService {

    private final MetricValueRepository metricValueRepository;
    private final JournalEntryRepository journalEntryRepository;
    private final MetricRepository metricRepository;

    public MetricValueService(
            MetricValueRepository metricValueRepository,
            JournalEntryRepository journalEntryRepository,
            MetricRepository metricRepository) {

        this.metricValueRepository = metricValueRepository;
        this.journalEntryRepository = journalEntryRepository;
        this.metricRepository = metricRepository;
    }

    // Create a metric value
    public MetricValueResponse createMetricValue(MetricValueRequest request) {

        // Find the journal entry
        JournalEntry journalEntry = journalEntryRepository
                .findById(request.getJournalEntryId())
                .orElseThrow(() -> new JournalEntryNotFoundException(
                        "Journal entry not found"));

        // Find the metric
        Metric metric = metricRepository
                .findById(request.getMetricId())
                .orElseThrow(() -> new MetricNotFoundException(
                        "Metric not found"));

        // Find the experiment associated with each
        Long journalExperimentId = journalEntry.getPhase().getExperiment().getId();

        Long metricExperimentId = metric.getExperiment().getId();

        // Ensure both belong to the same experiment
        if (!journalExperimentId.equals(metricExperimentId)) {
            throw new IllegalArgumentException(
                    "Metric and journal entry must belong to the same experiment");
        }

        // Create the metric value
        MetricValue metricValue = new MetricValue();

        metricValue.setJournalEntry(journalEntry);
        metricValue.setMetric(metric);
        metricValue.setValue(request.getValue());

        // Save it in the database
        MetricValue savedMetricValue = metricValueRepository.save(metricValue);

        return toResponse(savedMetricValue);
    }

    // Convert entity into response DTO
    private MetricValueResponse toResponse(MetricValue metricValue) {

        return new MetricValueResponse(
                metricValue.getId(),
                metricValue.getJournalEntry().getId(),
                metricValue.getMetric().getId(),
                metricValue.getValue());
    }

    public MetricValueResponse getMetricValueById(Long id) {

        MetricValue metricValue = metricValueRepository.findById(id)
                .orElseThrow(() -> new MetricValueNotFoundException(
                        "Metric value not found"));

        return toResponse(metricValue);
    }

    public List<MetricValueResponse> getMetricValuesByJournalEntryId(Long journalEntryId) {

        journalEntryRepository.findById(journalEntryId)
                .orElseThrow(() -> new JournalEntryNotFoundException(
                        "Journal entry not found"));

        return metricValueRepository.findByJournalEntryId(journalEntryId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<MetricValueResponse> getMetricValuesByMetricId(Long metricId) {

        metricRepository.findById(metricId)
                .orElseThrow(() -> new MetricNotFoundException(
                        "Metric not found"));

        return metricValueRepository.findByMetricId(metricId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public MetricValueResponse updateMetricValue(Long id, MetricValueRequest request) {

        // 1. Find existing MetricValue
        MetricValue existingMetricValue = metricValueRepository.findById(id)
                .orElseThrow(() -> new MetricValueNotFoundException(
                        "Metric value not found"));

        // 2. Find JournalEntry
        JournalEntry journalEntry = journalEntryRepository
                .findById(request.getJournalEntryId())
                .orElseThrow(() -> new JournalEntryNotFoundException(
                        "Journal entry not found"));

        // 3. Find Metric
        Metric metric = metricRepository
                .findById(request.getMetricId())
                .orElseThrow(() -> new MetricNotFoundException(
                        "Metric not found"));

        // 4. Validate experiment ownership
        Long journalExperimentId =
                journalEntry.getPhase().getExperiment().getId();

        Long metricExperimentId =
                metric.getExperiment().getId();

        if (!journalExperimentId.equals(metricExperimentId)) {
            throw new IllegalArgumentException(
                    "Metric and journal entry must belong to the same experiment");
        }

        // 5. Check for duplicate measurement
        boolean duplicate = metricValueRepository
                .existsByJournalEntryIdAndMetricId(
                        request.getJournalEntryId(),
                        request.getMetricId());

        if (duplicate &&
                (!existingMetricValue.getJournalEntry().getId()
                        .equals(request.getJournalEntryId())
                || !existingMetricValue.getMetric().getId()
                        .equals(request.getMetricId()))) {

            throw new DuplicateMetricValueException(
                    "This metric is already recorded for this journal entry");
        }

        // 6. Update the existing record
        existingMetricValue.setJournalEntry(journalEntry);
        existingMetricValue.setMetric(metric);
        existingMetricValue.setValue(request.getValue());

        // 7. Save and return
        MetricValue updatedMetricValue =
                metricValueRepository.save(existingMetricValue);

        return toResponse(updatedMetricValue);
    }

    public void deleteMetricValue(Long id) {

        MetricValue metricValue = metricValueRepository.findById(id)
                .orElseThrow(() -> new MetricValueNotFoundException(
                        "Metric value not found"));

        metricValueRepository.delete(metricValue);
    }
}
