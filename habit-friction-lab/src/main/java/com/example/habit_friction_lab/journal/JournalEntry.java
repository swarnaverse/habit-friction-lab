package com.example.habit_friction_lab.journal;

import java.time.LocalDate;

import com.example.habit_friction_lab.experiment.Experiment;
import com.example.habit_friction_lab.phase.ExperimentPhase;

import jakarta.persistence.*;

@Entity
public class JournalEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate entryDate;

    @Column(length = 2000)
    private String notes;

    @ManyToOne
    @JoinColumn(name = "phase_id")
    private ExperimentPhase phase;

    public JournalEntry() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public ExperimentPhase getPhase() {
        return phase;
    }

    public void setPhase(ExperimentPhase phase) {
        this.phase = phase;
    }

    
}