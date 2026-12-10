package com.example.habit_friction_lab.journal;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.habit_friction_lab.journal.dto.JournalEntryRequest;
import com.example.habit_friction_lab.journal.dto.JournalEntryResponse;
import com.example.habit_friction_lab.journal.exception.JournalEntryNotFoundException;
import com.example.habit_friction_lab.phase.ExperimentPhase;
import com.example.habit_friction_lab.phase.ExperimentPhaseRepository;
import com.example.habit_friction_lab.phase.exception.ExperimentPhaseNotFound;

@Service
public class JournalEntryService {

    private final JournalEntryRepository journalEntryRepository;
    private final ExperimentPhaseRepository experimentPhaseRepository;

    public JournalEntryService(
            JournalEntryRepository journalEntryRepository,
            ExperimentPhaseRepository experimentPhaseRepository) {

        this.journalEntryRepository = journalEntryRepository;
        this.experimentPhaseRepository = experimentPhaseRepository;
    }

    public JournalEntryResponse createJournalEntry(JournalEntryRequest request) {

        ExperimentPhase phase = experimentPhaseRepository
                .findById(request.getPhaseId())
                .orElseThrow(() -> new RuntimeException("Phase not found"));

        JournalEntry entry = new JournalEntry();

        entry.setEntryDate(request.getEntryDate());
        entry.setNotes(request.getNotes());
        entry.setPhase(phase);

        JournalEntry savedEntry = journalEntryRepository.save(entry);

        return toResponse(savedEntry);
    }

    public JournalEntryResponse getJournalEntryById(Long id) {

        JournalEntry entry = journalEntryRepository.findById(id)
                .orElseThrow(() -> new JournalEntryNotFoundException(
                        "Journal entry not found with id: " + id));

        return toResponse(entry);
    }

    private JournalEntryResponse toResponse(JournalEntry entry) {

        JournalEntryResponse response = new JournalEntryResponse();

        response.setId(entry.getId());
        response.setEntryDate(entry.getEntryDate());
        response.setNotes(entry.getNotes());
        response.setPhaseId(entry.getPhase().getId());

        return response;
    }

    public List<JournalEntryResponse> getAllJournalEntries() {

        return journalEntryRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<JournalEntryResponse> getJournalEntriesByPhase(Long phaseId) {

        ExperimentPhase phase = experimentPhaseRepository.findById(phaseId)
                .orElseThrow(() -> new ExperimentPhaseNotFound(
                        "Phase not found with id: " + phaseId));

        return journalEntryRepository.findByPhaseId(phaseId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public JournalEntryResponse updateJournalEntry(Long id, JournalEntryRequest request) {

        JournalEntry entry = journalEntryRepository.findById(id)
                .orElseThrow(() -> new JournalEntryNotFoundException(
                        "Journal entry not found with id: " + id));

        entry.setEntryDate(request.getEntryDate());
        entry.setNotes(request.getNotes());

        return toResponse(journalEntryRepository.save(entry));
    }

    public void deleteJournalEntry(Long id) {

        JournalEntry entry = journalEntryRepository.findById(id)
                .orElseThrow(() -> new JournalEntryNotFoundException(
                        "Journal entry not found with id: " + id));

        journalEntryRepository.delete(entry);
    }
}