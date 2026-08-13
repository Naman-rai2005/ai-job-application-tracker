package com.namanrai.jobtracker.repository;

import com.namanrai.jobtracker.entity.Application;
import com.namanrai.jobtracker.entity.ApplicationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    @EntityGraph(attributePaths = {"company", "contact"})
    Page<Application> findByStatus(
            ApplicationStatus status,
            Pageable pageable);

    @EntityGraph(attributePaths = {"company", "contact"})
    Page<Application> findByCompanyNameContainingIgnoreCase(
            String companyName,
            Pageable pageable);

    @EntityGraph(attributePaths = {"company", "contact"})
    Page<Application> findByRoleContainingIgnoreCase(
            String role,
            Pageable pageable);

    @Override
    @EntityGraph(attributePaths = {"company", "contact"})
    Page<Application> findAll(Pageable pageable);
}