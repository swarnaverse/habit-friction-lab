package com.example.habit_friction_lab.experiment.dto;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class CreateExperimentRequest {

    @NotBlank
    @Size(max = 150)
    private String title;

    @NotBlank
    private String hypothesis;

    @NotBlank
    private String intervention;

    @NotNull
    @Min(1)
    private Integer duration;

    public CreateExperimentRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getHypothesis() {
        return hypothesis;
    }

    public void setHypothesis(String hypothesis) {
        this.hypothesis = hypothesis;
    }

    public String getIntervention() {
        return intervention;
    }

    public void setIntervention(String intervention) {
        this.intervention = intervention;
    }

    public Integer getDuration() {
        return duration;
    }

    public void setDuration(Integer duration) {
        this.duration = duration;
    }

}