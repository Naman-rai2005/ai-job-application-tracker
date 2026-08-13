package com.namanrai.jobtracker.service;

import com.namanrai.jobtracker.dto.*;
import com.namanrai.jobtracker.entity.*;
import com.namanrai.jobtracker.exception.ResourceNotFoundException;
import com.namanrai.jobtracker.repository.*;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class InterviewRoundService {

    private final InterviewRoundRepository repo;
    private final ApplicationService apps;

    public InterviewRoundService(InterviewRoundRepository repo, ApplicationService apps) {
        this.repo = repo;
        this.apps = apps;
    }

    public List<InterviewRoundResponse> all(Long applicationId) {
        List<InterviewRound> rounds = applicationId == null
                ? repo.findAll()
                : repo.findByApplicationIdOrderByScheduledAtAsc(applicationId);
        return rounds.stream().map(this::out).toList();
    }

    public InterviewRoundResponse get(Long id) {
        return out(find(id));
    }

    public InterviewRoundResponse create(InterviewRoundRequest r) {
        InterviewRound x = new InterviewRound(
                null, r.roundName(), r.scheduledAt(), r.outcome(), r.notes(), apps.find(r.applicationId()));
        return out(repo.save(x));
    }

    public InterviewRoundResponse update(Long id, InterviewRoundRequest r) {
        InterviewRound x = find(id);
        x.setRoundName(r.roundName());
        x.setScheduledAt(r.scheduledAt());
        x.setOutcome(r.outcome());
        x.setNotes(r.notes());
        x.setApplication(apps.find(r.applicationId()));
        return out(repo.save(x));
    }

    public void delete(Long id) {
        repo.delete(find(id));
    }

    private InterviewRound find(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Interview round not found: " + id));
    }

    private InterviewRoundResponse out(InterviewRound x) {
        return new InterviewRoundResponse(
                x.getId(), x.getRoundName(), x.getScheduledAt(), x.getOutcome(),
                x.getNotes(), x.getApplication().getId());
    }
}
