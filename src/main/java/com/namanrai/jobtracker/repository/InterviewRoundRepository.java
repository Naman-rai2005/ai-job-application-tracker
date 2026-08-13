package com.namanrai.jobtracker.repository;

import com.namanrai.jobtracker.entity.InterviewRound;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InterviewRoundRepository extends JpaRepository<InterviewRound, Long > {
    List<InterviewRound > findByApplicationIdOrderByScheduledAtAsc(Long applicationId);
}
