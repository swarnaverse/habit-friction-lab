package com.example.habit_friction_lab.phase;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.habit_friction_lab.experiment.Experiment;
import com.example.habit_friction_lab.experiment.ExperimentRepository;
import com.example.habit_friction_lab.experiment.exception.ExperimentNotFoundException;
import com.example.habit_friction_lab.phase.dto.ExperimentPhaseRequest;
import com.example.habit_friction_lab.phase.dto.ExperimentPhaseResponse;
import com.example.habit_friction_lab.phase.exception.ExperimentPhaseNotFound;

@Service
public class ExperimentPhaseService {
    private final ExperimentPhaseRepository experimentPhaseRepository;
    private final ExperimentRepository experimentRepository;

    public ExperimentPhaseService(ExperimentPhaseRepository experimentPhaseRepository,
            ExperimentRepository experimentRepository) {
        this.experimentPhaseRepository = experimentPhaseRepository;
        this.experimentRepository = experimentRepository;
    }

    public ExperimentPhaseResponse createExperimentPhase(ExperimentPhaseRequest request) {

        Experiment experiment = experimentRepository
                .findById(request.getExperimentId())
                .orElseThrow(() -> new ExperimentNotFoundException(
                        "Experiment not found with id: " + request.getExperimentId()));

        ExperimentPhase phase = new ExperimentPhase();
        phase.setName(request.getName());
        phase.setStartDate(request.getStartDate());
        phase.setEndDate(request.getEndDate());
        phase.setExperiment(experiment);

        ExperimentPhase savedPhase = experimentPhaseRepository.save(phase);

        return toResponse(savedPhase);
    }

    public ExperimentPhaseResponse getExperimentPhaseById(Long id) {
        ExperimentPhase experimentPhase = experimentPhaseRepository.findById(id)
                .orElseThrow(() -> new ExperimentPhaseNotFound("Experiment phase not found with id: " + id));
        return toResponse(experimentPhase);
    }

    public ExperimentPhaseResponse updateExperimentPhase(Long id, ExperimentPhaseRequest updatedExperimentPhase) {
        ExperimentPhase existingExperimentPhase = experimentPhaseRepository.findById(id)
                .orElseThrow(() -> new ExperimentPhaseNotFound("Experiment phase not found with id: " + id));
        existingExperimentPhase.setName(updatedExperimentPhase.getName());
        existingExperimentPhase.setStartDate(updatedExperimentPhase.getStartDate());
        existingExperimentPhase.setEndDate(updatedExperimentPhase.getEndDate());
        return toResponse(experimentPhaseRepository.save(existingExperimentPhase));
    }

    public void deleteExperimentPhase(Long id) {
        ExperimentPhase existingExperimentPhase = experimentPhaseRepository.findById(id)
                .orElseThrow(() -> new ExperimentPhaseNotFound("Experiment phase not found with id: " + id));
        experimentPhaseRepository.delete(existingExperimentPhase);
    }

    private ExperimentPhaseResponse toResponse(ExperimentPhase experimentPhase) {
        return new ExperimentPhaseResponse(
                experimentPhase.getName(),
                experimentPhase.getStartDate(),
                experimentPhase.getEndDate(),
                experimentPhase.getExperiment().getId(),
                experimentPhase.getId());
    }

    public List<ExperimentPhaseResponse> getAllExperimentPhases() {
        return experimentPhaseRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<ExperimentPhaseResponse> getExperimentPhasesByExperimentId(Long experimentId) {
        experimentRepository.findById(experimentId)
                .orElseThrow(() -> new ExperimentNotFoundException(
                        "Experiment not found with id: " + experimentId));
        List<ExperimentPhase> phases = experimentPhaseRepository.findByExperimentId(experimentId);
        return phases.stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

}
