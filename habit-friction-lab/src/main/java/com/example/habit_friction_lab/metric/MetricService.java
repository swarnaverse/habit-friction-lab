package com.example.habit_friction_lab.metric;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.habit_friction_lab.experiment.Experiment;
import com.example.habit_friction_lab.experiment.ExperimentRepository;
import com.example.habit_friction_lab.experiment.exception.ExperimentNotFoundException;
import com.example.habit_friction_lab.metric.dto.MetricRequest;
import com.example.habit_friction_lab.metric.dto.MetricResponse;
import com.example.habit_friction_lab.metric.exception.MetricNotFoundException;

@Service
public class MetricService {

    private final MetricRepository metricRepository;
    private final ExperimentRepository experimentRepository;

    public MetricService(
            MetricRepository metricRepository,
            ExperimentRepository experimentRepository) {
        this.metricRepository = metricRepository;
        this.experimentRepository = experimentRepository;
    }

    public MetricResponse createMetric(MetricRequest request) {

        Experiment experiment = experimentRepository.findById(request.getExperimentId())
                .orElseThrow(() -> new ExperimentNotFoundException(
                        "Experiment not found with ID: " + request.getExperimentId()));

        Metric metric = new Metric();

        metric.setName(request.getName());
        metric.setCategory(request.getCategory());
        metric.setDesiredDirection(request.getDesiredDirection());
        metric.setUnit(request.getUnit());
        metric.setTargetValue(request.getTargetValue());
        metric.setExperiment(experiment);

        Metric savedMetric = metricRepository.save(metric);

        return toResponse(savedMetric);

    }

    public List<MetricResponse> getAllMetricsByExperimentId(Long experimentId) {

        experimentRepository.findById(experimentId)
                .orElseThrow(() -> new ExperimentNotFoundException(
                        "Experiment not found with ID: " + experimentId));

        return metricRepository.findByExperimentId(experimentId)
                .stream()
                .map(this::toResponse)
                .toList();
    }


    private MetricResponse toResponse(Metric metric) {
        MetricResponse response = new MetricResponse();
        response.setId(metric.getId());
        response.setName(metric.getName());
        response.setCategory(metric.getCategory());
        response.setDesiredDirection(metric.getDesiredDirection());
        response.setUnit(metric.getUnit());
        response.setTargetValue(metric.getTargetValue());
        response.setExperimentId(metric.getExperiment().getId());
        return response;
    }

    public MetricResponse getMetricById(Long id) {

        Metric metric = metricRepository.findById(id)
                .orElseThrow(() -> new MetricNotFoundException(
                        "Metric not found with ID: " + id));

        return toResponse(metric);
    }

    public void deleteMetric(Long id) {

        Metric metric = metricRepository.findById(id)
                .orElseThrow(() -> new MetricNotFoundException(
                        "Metric not found with ID: " + id));

        metricRepository.delete(metric);
    }
}