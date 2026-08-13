package com.namanrai.jobtracker.controller;

import com.namanrai.jobtracker.dto.*;
import com.namanrai.jobtracker.service.CompanyService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/companies")
public class CompanyController {
    private final CompanyService s;
    public CompanyController(CompanyService s) {
        this.s = s;
    }
@GetMapping
public List<CompanyResponse > all() {
        return s.all();
    }
@GetMapping("/{id}")
public CompanyResponse get(
    @PathVariable Long id) {
        return s.get(id);
    }
@PostMapping
public ResponseEntity<CompanyResponse > create(
@Valid
    @RequestBody CompanyRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(s.create(r));
    }
@PutMapping("/{id}")
public CompanyResponse update(
    @PathVariable Long id,
@Valid
    @RequestBody CompanyRequest r) {
        return s.update(id, r);
    }
@DeleteMapping("/{id}")
public ResponseEntity<Void > delete(
    @PathVariable Long id) {
        s.delete(id);
        return ResponseEntity.noContent().build();
    }
}
