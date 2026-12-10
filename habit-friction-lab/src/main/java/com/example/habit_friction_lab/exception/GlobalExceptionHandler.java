package com.example.habit_friction_lab.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.habit_friction_lab.experiment.exception.ExperimentNotFoundException;
import com.example.habit_friction_lab.phase.exception.ExperimentPhaseNotFound;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ExperimentNotFoundException.class)
    public ResponseEntity<String> handleExperimentNotFound(
            ExperimentNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

     @ExceptionHandler(ExperimentPhaseNotFound.class)
    public ResponseEntity<String> handleExperimentPhaseNotFound(ExperimentPhaseNotFound ex) {
        return ResponseEntity.status(404).body(ex.getMessage());
    }
}