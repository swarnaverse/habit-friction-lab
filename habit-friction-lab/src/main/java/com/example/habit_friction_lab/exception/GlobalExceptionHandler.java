
package com.example.habit_friction_lab.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.habit_friction_lab.experiment.exception.ExperimentNotFoundException;
import com.example.habit_friction_lab.phase.exception.ExperimentPhaseNotFound;
import com.example.habit_friction_lab.journal.exception.JournalEntryNotFoundException;
import com.example.habit_friction_lab.metric.exception.MetricNotFoundException;
import com.example.habit_friction_lab.metricvalue.exception.MetricValueNotFoundException;
import com.example.habit_friction_lab.metricvalue.exception.DuplicateMetricValueException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Experiment not found
    @ExceptionHandler(ExperimentNotFoundException.class)
    public ResponseEntity<String> handleExperimentNotFound(
            ExperimentNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    // Experiment phase not found
    @ExceptionHandler(ExperimentPhaseNotFound.class)
    public ResponseEntity<String> handleExperimentPhaseNotFound(
            ExperimentPhaseNotFound exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    // Journal entry not found
    @ExceptionHandler(JournalEntryNotFoundException.class)
    public ResponseEntity<String> handleJournalEntryNotFound(
            JournalEntryNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    // Metric not found
    @ExceptionHandler(MetricNotFoundException.class)
    public ResponseEntity<String> handleMetricNotFound(
            MetricNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    // Metric value not found
    @ExceptionHandler(MetricValueNotFoundException.class)
    public ResponseEntity<String> handleMetricValueNotFound(
            MetricValueNotFoundException exception) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }

    // Duplicate metric value
    @ExceptionHandler(DuplicateMetricValueException.class)
    public ResponseEntity<String> handleDuplicateMetricValue(
            DuplicateMetricValueException exception) {

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(exception.getMessage());
    }

    // Invalid business operation
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(
            IllegalArgumentException exception) {

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(exception.getMessage());
    }
}
