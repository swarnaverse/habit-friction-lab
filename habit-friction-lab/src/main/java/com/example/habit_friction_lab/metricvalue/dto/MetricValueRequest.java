package com.example.habit_friction_lab.metricvalue.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class MetricValueRequest {

    @NotNull
    @Positive
    private Long journalEntryId;

    @NotNull
    @Positive
    private Long metricId;

    @NotNull
    private Double value;

    public MetricValueRequest() {
    }

    public MetricValueRequest(Long journalEntryId, Long metricId, Double value) {
        this.journalEntryId = journalEntryId;
        this.metricId = metricId;
        this.value = value;
    }

    public Long getJournalEntryId() {
        return journalEntryId;
    }

    public void setJournalEntryId(Long journalEntryId) {
        this.journalEntryId = journalEntryId;
    }

    public Long getMetricId() {
        return metricId;
    }

    public void setMetricId(Long metricId) {
        this.metricId = metricId;
    }

    public Double getValue() {
        return value;
    }

    public void setValue(Double value) {
        this.value = value;
    }

    
}