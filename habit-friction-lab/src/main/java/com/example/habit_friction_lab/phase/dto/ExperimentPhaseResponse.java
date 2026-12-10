package com.example.habit_friction_lab.phase.dto;

import java.time.LocalDate;

public class ExperimentPhaseResponse {
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long experimentId;
    private Long id;

    public ExperimentPhaseResponse() {
    }

    public ExperimentPhaseResponse(String name, LocalDate startDate, LocalDate endDate, Long experimentId, Long id) {
        this.name = name;
        this.startDate = startDate;
        this.endDate = endDate;
        this.experimentId = experimentId;
        this.id = id;
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    public Long getExperimentId() {
        return experimentId;
    }

    public void setExperimentId(Long experimentId) {
        this.experimentId = experimentId;
    }
    
}
