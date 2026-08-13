package com.namanrai.jobtracker.service;

import com.namanrai.jobtracker.dto.*;
import com.namanrai.jobtracker.entity.Company;
import com.namanrai.jobtracker.exception.ResourceNotFoundException;
import com.namanrai.jobtracker.repository.CompanyRepository;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class CompanyService {
    private final CompanyRepository repo;
    public CompanyService(CompanyRepository repo) {
        this.repo = repo;
    }
    public List<CompanyResponse > all() {
        return repo.findAll().stream().map(this::out).toList();
    }
    public CompanyResponse get(Long id) {
        return out(find(id));
    }
    public CompanyResponse create(CompanyRequest r) {
        return out(repo.save(new Company(null, r.name(), r.website(),
             r.industry(), r.location(), new ArrayList<> (), new ArrayList<> ())));
    }
    public CompanyResponse update(Long id, CompanyRequest r) {
        Company c = find(id);
        c.setName(r.name());
        c.setWebsite(r.website());
        c.setIndustry(r.industry());
        c.setLocation(r.location());
        return out(repo.save(c));
    }
    public void delete(Long id) {
        repo.delete(find(id));
    }
    public Company find(Long id) {
        return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Company not found: " + id));
    }
    private CompanyResponse out(Company c) {
        return new CompanyResponse(c.getId(), c.getName(), c.getWebsite(), c.getIndustry(), c.getLocation());
    }
}
