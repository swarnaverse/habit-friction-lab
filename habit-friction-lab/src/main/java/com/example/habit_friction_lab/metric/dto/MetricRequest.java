package com.example.habit_friction_lab.metric.dto;

import com.example.habit_friction_lab.metric.MetricCategory;
import com.example.habit_friction_lab.metric.MetricDirection;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class MetricRequest {

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotNull
    private MetricCategory category;

    @NotNull
    private MetricDirection desiredDirection;

    @NotBlank
    private String unit;

    private Double targetValue;

    @NotNull
    @Positive
    private Long experimentId;

    public MetricRequest() {
    }

    public MetricRequest(String name, MetricCategory category, MetricDirection desiredDirection, String unit, Double targetValue, Long experimentId) {
        this.name = name;
        this.category = category;
        this.desiredDirection = desiredDirection;
        this.unit = unit;
        this.targetValue = targetValue;
        this.experimentId = experimentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public MetricCategory getCategory() {
        return category;
    }

    public void setCategory(MetricCategory category) {
        this.category = category;
    }

    public MetricDirection getDesiredDirection() {
        return desiredDirection;
    }

    public void setDesiredDirection(MetricDirection desiredDirection) {
        this.desiredDirection = desiredDirection;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public Double getTargetValue() {
        return targetValue;
    }

    public void setTargetValue(Double targetValue) {
        this.targetValue = targetValue;
    }

    public Long getExperimentId() {
        return experimentId;
    }

    public void setExperimentId(Long experimentId) {
        this.experimentId = experimentId;
    }

    
}