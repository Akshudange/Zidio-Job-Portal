package com.zidio_connection_Repository;

import com.zidio_connection_Entity.Application;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    List<Application>findByJobseekerId(String jobseekerId);
    List<Application>findByRecruiterId(String recruiterId);
    List<Application>findByJobId(Long jobId);
}
