package com.example.habit_friction_lab.phase;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.habit_friction_lab.phase.dto.ExperimentPhaseRequest;
import com.example.habit_friction_lab.phase.dto.ExperimentPhaseResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ExperimentPhaseController {

    private final ExperimentPhaseService experimentPhaseService;

    public ExperimentPhaseController(ExperimentPhaseService experimentPhaseService) {
        this.experimentPhaseService = experimentPhaseService;
    }

    // Create a phase
    @PostMapping("/phases")
    public ExperimentPhaseResponse createPhase(
            @Valid @RequestBody ExperimentPhaseRequest request) {
        return experimentPhaseService.createExperimentPhase(request);
    }

    // Get one phase
    @GetMapping("/phases/{id}")
    public ExperimentPhaseResponse getPhase(@PathVariable Long id) {
        return experimentPhaseService.getExperimentPhaseById(id);
    }

    // Get all phases belonging to an experiment
    @GetMapping("/experiments/{experimentId}/phases")
    public List<ExperimentPhaseResponse> getPhasesByExperiment(
            @PathVariable Long experimentId) {
        return experimentPhaseService.getExperimentPhasesByExperimentId(experimentId);
    }

    // Update a phase
    @PutMapping("/phases/{id}")
    public ExperimentPhaseResponse updatePhase(
            @PathVariable Long id,
            @Valid @RequestBody ExperimentPhaseRequest request) {
        return experimentPhaseService.updateExperimentPhase(id, request);
    }

    // Delete a phase
    @DeleteMapping("/phases/{id}")
    public ResponseEntity<Void> deletePhase(@PathVariable Long id) {
        experimentPhaseService.deleteExperimentPhase(id);
        return ResponseEntity.noContent().build();
    }
}