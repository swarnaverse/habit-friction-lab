package com.example.habit_friction_lab.metricvalue.dto;

public class MetricValueResponse {

    private Long id;
    private Long journalEntryId;
    private Long metricId;
    private Double value;

    public MetricValueResponse() {
    }

    public MetricValueResponse(Long id, Long journalEntryId, Long metricId, Double value) {
        this.id = id;
        this.journalEntryId = journalEntryId;
        this.metricId = metricId;
        this.value = value;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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