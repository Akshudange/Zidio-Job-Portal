package com.jobPortal.Repository;

import com.jobPortal.Entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RecruiterRepository extends JpaRepository<Recruiter, Long> {

    Optional<Recruiter>findByuserId(Long userId);
}
