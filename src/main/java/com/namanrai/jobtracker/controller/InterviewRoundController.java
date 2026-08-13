package com.namanrai.jobtracker.controller;

import com.namanrai.jobtracker.dto.*;
import com.namanrai.jobtracker.service.InterviewRoundService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/interview-rounds")
public class InterviewRoundController {
    private final InterviewRoundService s;
    public InterviewRoundController(InterviewRoundService s) {
        this.s = s;
    }
@GetMapping
public List<InterviewRoundResponse > all(
    @RequestParam(required = false) Long applicationId) {
        return s.all(applicationId);
    }
@GetMapping("/{id}")
public InterviewRoundResponse get(
    @PathVariable Long id) {
        return s.get(id);
    }
@PostMapping
public ResponseEntity<InterviewRoundResponse > create(
@Valid
    @RequestBody InterviewRoundRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(s.create(r));
    }
@PutMapping("/{id}")
public InterviewRoundResponse update(
    @PathVariable Long id,
@Valid
    @RequestBody InterviewRoundRequest r) {
        return s.update(id, r);
    }
@DeleteMapping("/{id}")
public ResponseEntity<Void > delete(
    @PathVariable Long id) {
        s.delete(id);
        return ResponseEntity.noContent().build();
    }
}
