package com.jobPortal.Repository;

import com.jobPortal.Entity.Jobseeker;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobseekerRepository extends JpaRepository<Jobseeker, Long> {
    Optional<Jobseeker>findByuserId(Long userId);
}
