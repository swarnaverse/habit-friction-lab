package com.example.habit_friction_lab.experiment;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.habit_friction_lab.experiment.dto.CreateExperimentRequest;
import com.example.habit_friction_lab.experiment.dto.ExperimentResponse;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/api/experiments")
public class ExperimentController {
    private final ExperimentService experimentService;

    public ExperimentController(ExperimentService experimentService) {
        this.experimentService = experimentService;
    }

    @PostMapping
    public ExperimentResponse createExperiment(@Valid @RequestBody CreateExperimentRequest request) {
        // TODO: process POST request
        return experimentService.createExperiment(request);
    }

    @GetMapping
    public List<ExperimentResponse> getAllExperiments() {
        return experimentService.getAllExperiments();
    }

    @GetMapping("/{id}")
    public ExperimentResponse getExperimentById(@PathVariable Long id) {
        return experimentService.getExperimentById(id);
    }

    @PutMapping("/{id}")
    public ExperimentResponse updateExperiment(@PathVariable Long id,
            @Valid @RequestBody CreateExperimentRequest request) {
        return experimentService.updateExperiment(id, request);
    }

    @DeleteMapping("/{id}")
    public void deleteExperiment(@PathVariable Long id) {
        experimentService.deleteExperiment(id);
    }

}
