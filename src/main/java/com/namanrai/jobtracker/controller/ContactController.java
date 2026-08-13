package com.namanrai.jobtracker.controller;

import com.namanrai.jobtracker.dto.*;
import com.namanrai.jobtracker.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@RequestMapping("/contacts")
public class ContactController {
    private final ContactService s;
    public ContactController(ContactService s) {
        this.s = s;
    }
@GetMapping
public List<ContactResponse > all(
    @RequestParam(required = false) Long companyId) {
        return s.all(companyId);
    }
@GetMapping("/{id}")
public ContactResponse get(
    @PathVariable Long id) {
        return s.get(id);
    }
@PostMapping
public ResponseEntity<ContactResponse > create(
@Valid
    @RequestBody ContactRequest r) {
        return ResponseEntity.status(HttpStatus.CREATED).body(s.create(r));
    }
@PutMapping("/{id}")
public ContactResponse update(
    @PathVariable Long id,
@Valid
    @RequestBody ContactRequest r) {
        return s.update(id, r);
    }
@DeleteMapping("/{id}")
public ResponseEntity<Void > delete(
    @PathVariable Long id) {
        s.delete(id);
        return ResponseEntity.noContent().build();
    }
}
