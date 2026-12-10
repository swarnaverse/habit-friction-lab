package com.example.habit_friction_lab.metric;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.habit_friction_lab.metric.dto.MetricRequest;
import com.example.habit_friction_lab.metric.dto.MetricResponse;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MetricController {

    private final MetricService metricService;

    public MetricController(MetricService metricService) {
        this.metricService = metricService;
    }

    @PostMapping("/metrics")
    public MetricResponse createMetric(@Valid @RequestBody MetricRequest request) {
        return metricService.createMetric(request);
    }

    @GetMapping("/experiments/{experimentId}/metrics")
    public List<MetricResponse> getMetricsByExperiment(@PathVariable Long experimentId) {
        return metricService.getAllMetricsByExperimentId(experimentId);
    }

    @GetMapping("/metrics/{id}")
    public MetricResponse getMetricById(@PathVariable Long id) {
        return metricService.getMetricById(id);
    }

    @DeleteMapping("/metrics/{id}")
    public ResponseEntity<Void> deleteMetric(@PathVariable Long id) {
        metricService.deleteMetric(id);
        return ResponseEntity.noContent().build();
    }
}