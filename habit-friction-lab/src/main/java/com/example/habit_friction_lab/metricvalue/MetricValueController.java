
package com.example.habit_friction_lab.metricvalue;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.habit_friction_lab.metricvalue.dto.MetricValueRequest;
import com.example.habit_friction_lab.metricvalue.dto.MetricValueResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class MetricValueController {

    private final MetricValueService metricValueService;

    public MetricValueController(MetricValueService metricValueService) {
        this.metricValueService = metricValueService;
    }

    // Create a metric value
    @PostMapping("/metric-values")
    public MetricValueResponse createMetricValue(
            @Valid @RequestBody MetricValueRequest request) {

        return metricValueService.createMetricValue(request);
    }

    // Get metric value by ID
    @GetMapping("/metric-values/{id}")
    public MetricValueResponse getMetricValueById(
            @PathVariable Long id) {

        return metricValueService.getMetricValueById(id);
    }

    // Get all metric values for a journal entry
    @GetMapping("/journal-entries/{journalEntryId}/metric-values")
    public List<MetricValueResponse> getMetricValuesByJournalEntry(
            @PathVariable Long journalEntryId) {

        return metricValueService
                .getMetricValuesByJournalEntryId(journalEntryId);
    }

    // Get measurement history for a metric
    @GetMapping("/metrics/{metricId}/metric-values")
    public List<MetricValueResponse> getMetricValuesByMetric(
            @PathVariable Long metricId) {

        return metricValueService
                .getMetricValuesByMetricId(metricId);
    }

    // Update a metric value
    @PutMapping("/metric-values/{id}")
    public MetricValueResponse updateMetricValue(
            @PathVariable Long id,
            @Valid @RequestBody MetricValueRequest request) {

        return metricValueService.updateMetricValue(id, request);
    }

    // Delete a metric value
    @DeleteMapping("/metric-values/{id}")
    public ResponseEntity<Void> deleteMetricValue(
            @PathVariable Long id) {

        metricValueService.deleteMetricValue(id);

        return ResponseEntity.noContent().build();
    }
}
