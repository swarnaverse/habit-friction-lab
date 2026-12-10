package com.example.habit_friction_lab.metric.dto;

import com.example.habit_friction_lab.metric.MetricCategory;
import com.example.habit_friction_lab.metric.MetricDirection;

public class MetricResponse {

    private Long id;
    private String name;
    private MetricCategory category;
    private MetricDirection desiredDirection;
    private String unit;
    private Double targetValue;
    private Long experimentId;

    public MetricResponse() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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