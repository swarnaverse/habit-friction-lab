package com.example.habit_friction_lab.experiment;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.habit_friction_lab.experiment.dto.CreateExperimentRequest;
import com.example.habit_friction_lab.experiment.dto.ExperimentResponse;
import com.example.habit_friction_lab.experiment.exception.ExperimentNotFoundException;

@Service
public class ExperimentService {
    private final ExperimentRepository experimentRepository;

    public ExperimentService(ExperimentRepository experimentRepository) {
        this.experimentRepository = experimentRepository;
    }

    public ExperimentResponse createExperiment(CreateExperimentRequest request) {
        Experiment experiment = new Experiment();
        experiment.setTitle(request.getTitle());
        experiment.setHypothesis(request.getHypothesis());
        experiment.setIntervention(request.getIntervention());
        experiment.setDuration(request.getDuration());

        if (experiment.getStatus() == null) {
            experiment.setStatus(ExperimentStatus.PLANNED);
        }

        Experiment savedExperiment = experimentRepository.save(experiment);

        return toResponse(savedExperiment);
    }

    public List<ExperimentResponse> getAllExperiments() {
        return experimentRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private ExperimentResponse toResponse(Experiment experiment) {
        ExperimentResponse response = new ExperimentResponse();
        response.setId(experiment.getId());
        response.setTitle(experiment.getTitle());
        response.setHypothesis(experiment.getHypothesis());
        response.setIntervention(experiment.getIntervention());
        response.setDuration(experiment.getDuration());
        response.setStatus(experiment.getStatus());
        response.setCreatedAt(experiment.getCreatedAt());
        return response;
    }

    public ExperimentResponse getExperimentById(Long id) {
        Experiment experiment = experimentRepository.findById(id)
                .orElseThrow(() -> new ExperimentNotFoundException("Experiment not found with id: " + id));
        return toResponse(experiment);
    }

    public ExperimentResponse updateExperiment(
            Long id, CreateExperimentRequest request) {

        Experiment experiment = experimentRepository.findById(id)
                .orElseThrow(() -> new ExperimentNotFoundException(
                        "Experiment not found with ID: " + id));

        experiment.setTitle(request.getTitle());
        experiment.setHypothesis(request.getHypothesis());
        experiment.setIntervention(request.getIntervention());
        experiment.setDuration(request.getDuration());

        Experiment updatedExperiment = experimentRepository.save(experiment);

        return toResponse(updatedExperiment);
    }

    public void deleteExperiment(Long id) {

        Experiment experiment = experimentRepository.findById(id)
                .orElseThrow(() -> new ExperimentNotFoundException(
                        "Experiment not found with ID: " + id
                ));

        experimentRepository.delete(experiment);
    }
}
