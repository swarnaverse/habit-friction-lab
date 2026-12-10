package com.example.habit_friction_lab.journal.dto;

import java.time.LocalDate;

public class JournalEntryResponse {
    Long id;
    String notes;
    LocalDate entryDate;
    Long phaseId;
    public JournalEntryResponse(){
        
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNotes() {
        return notes;
    }
    public void setNotes(String notes) {
        this.notes = notes;
    }
    public LocalDate getEntryDate() {
        return entryDate;
    }
    public void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }
    public Long getPhaseId() {
        return phaseId;
    }
    public void setPhaseId(Long phaseId) {
        this.phaseId = phaseId;
    }

    

}
