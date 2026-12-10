
package com.example.habit_friction_lab.journal;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.habit_friction_lab.journal.dto.JournalEntryRequest;
import com.example.habit_friction_lab.journal.dto.JournalEntryResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class JournalEntryController {

    private final JournalEntryService journalEntryService;

    public JournalEntryController(JournalEntryService journalEntryService) {
        this.journalEntryService = journalEntryService;
    }

    // Create a journal entry
    @PostMapping("/journal-entries")
    public JournalEntryResponse createJournalEntry(
            @Valid @RequestBody JournalEntryRequest request) {

        return journalEntryService.createJournalEntry(request);
    }

    // Get all journal entries
    @GetMapping("/journal-entries")
    public List<JournalEntryResponse> getAllJournalEntries() {

        return journalEntryService.getAllJournalEntries();
    }

    // Get journal entry by ID
    @GetMapping("/journal-entries/{id}")
    public JournalEntryResponse getJournalEntryById(
            @PathVariable Long id) {

        return journalEntryService.getJournalEntryById(id);
    }

    // Get journal entries by phase
    @GetMapping("/phases/{phaseId}/journal-entries")
    public List<JournalEntryResponse> getJournalEntriesByPhase(
            @PathVariable Long phaseId) {

        return journalEntryService.getJournalEntriesByPhase(phaseId);
    }

    // Update journal entry
    @PutMapping("/journal-entries/{id}")
    public JournalEntryResponse updateJournalEntry(
            @PathVariable Long id,
            @Valid @RequestBody JournalEntryRequest request) {

        return journalEntryService.updateJournalEntry(id, request);
    }

    // Delete journal entry
    @DeleteMapping("/journal-entries/{id}")
    public ResponseEntity<Void> deleteJournalEntry(
            @PathVariable Long id) {

        journalEntryService.deleteJournalEntry(id);

        return ResponseEntity.noContent().build();
    }
}
