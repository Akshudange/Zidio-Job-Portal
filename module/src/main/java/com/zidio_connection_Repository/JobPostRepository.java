package com.zidio_connection_Repository;

import com.zidio_connection_Entity.JobPost;
import com.zidio_connection_Enum.JobType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobPostRepository  extends JpaRepository<JobPost, Long> {
    List<JobPost>findByRecruiterId(Long recruiterid);
    List<JobPost>findByJobType(JobType jobType);
    List<JobPost>findByJobTitle(String jobTitle);
    List<JobPost>findByJobLocation(String jobLocation);
    List<JobPost>findByCompanyName(String companyName);



}
