package com.namanrai.jobtracker.service;

import com.namanrai.jobtracker.dto.*;
import com.namanrai.jobtracker.entity.*;
import com.namanrai.jobtracker.exception.ResourceNotFoundException;
import com.namanrai.jobtracker.repository.*;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

@Service
public class ApplicationService {

    private final ApplicationRepository repo;
    private final CompanyService companies;
    private final ContactService contacts;

    public ApplicationService(ApplicationRepository repo, CompanyService companies, ContactService contacts) {
        this.repo = repo;
        this.companies = companies;
        this.contacts = contacts;
    }

    public Page<ApplicationResponse> search(
            ApplicationStatus status, String company, String role, int page, int size) {
        Pageable p = PageRequest.of(page, size, Sort.by("appliedDate").descending());
        Page<Application> result;

        if (status != null) {
            result = repo.findByStatus(status, p);
        } else if (company != null && !company.isBlank()) {
            result = repo.findByCompanyNameContainingIgnoreCase(company, p);
        } else if (role != null && !role.isBlank()) {
            result = repo.findByRoleContainingIgnoreCase(role, p);
        } else {
            result = repo.findAll(p);
        }

        return result.map(this::out);
    }

    public ApplicationResponse get(Long id) {
        return out(find(id));
    }

    public ApplicationResponse create(ApplicationRequest r) {
        Application a = new Application();
        apply(a, r);
        return out(repo.save(a));
    }

    public ApplicationResponse update(Long id, ApplicationRequest r) {
        Application a = find(id);
        apply(a, r);
        return out(repo.save(a));
    }

    public void delete(Long id) {
        repo.delete(find(id));
    }

    public Application find(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found: " + id));
    }

    public void saveAiResult(Long id, AiAnalysisResponse x) {
        Application a = find(id);
        a.setMatchScore(x.matchScore());
        a.setMatchingSkills(String.join(", ", x.matchingSkills()));
        a.setMissingSkills(String.join(", ", x.missingSkills()));
        repo.save(a);
    }

    private void apply(Application a, ApplicationRequest r) {
        a.setRole(r.role());
        a.setJobDescription(r.jobDescription());
        a.setStatus(r.status());
        a.setAppliedDate(r.appliedDate());
        a.setSource(r.source());
        a.setCompany(companies.find(r.companyId()));
        a.setContact(r.contactId() == null ? null : contacts.find(r.contactId()));
    }

    private ApplicationResponse out(Application a) {
        return new ApplicationResponse(
                a.getId(), a.getRole(), a.getJobDescription(), a.getStatus(),
                a.getAppliedDate(), a.getSource(), a.getMatchScore(), a.getMatchingSkills(),
                a.getMissingSkills(), a.getCompany().getId(), a.getCompany().getName(),
                a.getContact() == null ? null : a.getContact().getId());
    }
}
