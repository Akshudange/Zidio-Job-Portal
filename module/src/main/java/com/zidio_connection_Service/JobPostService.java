package com.zidio_connection_Service;


import com.zidio_connection_DTO.JobPostDTO;
import com.zidio_connection_Entity.JobPost;
import com.zidio_connection_Enum.JobType;
import com.zidio_connection_Repository.JobPostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobPostService {

    @Autowired
    private JobPostRepository jobPostRepo;

    public JobPost createJob(Long recruiteId, JobPostDTO dto){
        JobPost job = new JobPost();
        job.setRecruiterId(recruiteId);
        job.setJobDescription(dto.getJobDescription());
        job.setCompanyName(dto.getCompanyName());
        job.setJobTitle(dto.getJobTitle());
        job.setJobType(JobType.valueOf(dto.getJobType()));
        job.setJobLocation(dto.getJobLocation());
        job.setRemote(dto.getRemote());
        job.setPostedDate(dto.getPostedDate());
        job.setDeadlineDate(dto.getDeadlineDate());

        return jobPostRepo.save(job);
    }

        public List<JobPost>getAllJob(){
        return jobPostRepo.findAll();
        }

        public List<JobPost>getJobByRecruiter(Long recruiterId){
        return jobPostRepo.findByRecruiterId(recruiterId);
        }

        public List<JobPost>getJobByJobTitle(String jobTitle){
        return jobPostRepo.findByJobTitle(jobTitle);
        }

        public List<JobPost>getJobByJobType(JobType jobType){
        return jobPostRepo.findByJobType(jobType);
        }

        public List<JobPost>searchJobByLocation(String jobLocation){
        return jobPostRepo.findByJobLocation(jobLocation);
        }

        public List<JobPost>searchJobByCompanyName(String companyname){
        return jobPostRepo.findByCompanyName(companyname);
        }

        public JobPost searchJobByJobId(Long id){
        return jobPostRepo.findById(id).orElseThrow(()-> new RuntimeException("job not found"));
        }
}
