package com.namanrai.jobtracker.service;

import com.namanrai.jobtracker.dto.*;
import com.namanrai.jobtracker.entity.*;
import com.namanrai.jobtracker.exception.ResourceNotFoundException;
import com.namanrai.jobtracker.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ContactService {
    private final ContactRepository repo;
    private final CompanyService companies;
    public ContactService(ContactRepository repo, CompanyService companies) {
        this.repo = repo;
        this.companies = companies;
    }
    public List<ContactResponse > all(Long companyId) {
        var list = companyId == null ? repo.findAll(): repo.findByCompanyId(companyId);
        return list.stream().map(this::out).toList();
    }
    public ContactResponse get(Long id) {
        return out(find(id));
    }
    public ContactResponse create(ContactRequest r) {
        Contact c = new Contact(null, r.name(), r.role(), r.email(),
             r.linkedinUrl(), companies.find(r.companyId()));
        return out(repo.save(c));
    }
    public ContactResponse update(Long id, ContactRequest r) {
        Contact c = find(id);
        c.setName(r.name());
        c.setRole(r.role());
        c.setEmail(r.email());
        c.setLinkedinUrl(r.linkedinUrl());
        c.setCompany(companies.find(r.companyId()));
        return out(repo.save(c));
    }
    public void delete(Long id) {
        repo.delete(find(id));
    }
    public Contact find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Contact not found: " + id));
    }
    private ContactResponse out(Contact c) {
        return new ContactResponse(c.getId(), c.getName(), c.getRole(),
             c.getEmail(), c.getLinkedinUrl(), c.getCompany().getId(),
            
        c.getCompany().getName());
    }
}
