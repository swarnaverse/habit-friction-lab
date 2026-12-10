package com.example.habit_friction_lab.journal;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface JournalEntryRepository extends JpaRepository<JournalEntry, Long> {
    List<JournalEntry> findByPhaseId(Long phaseId);
}
