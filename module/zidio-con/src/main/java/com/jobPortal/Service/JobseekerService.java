package com.jobPortal.Service;


import com.jobPortal.DTD.JobSeekerDTO;
import com.jobPortal.Entity.Jobseeker;
import com.jobPortal.Repository.JobseekerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class JobseekerService {

    @Autowired
    private JobseekerRepository jobseekerRepo;

    public Jobseeker createJobseekerProfile(Long userId, JobSeekerDTO dto){
        Jobseeker jobseek = new Jobseeker();
        jobseek.setUserId(userId);
        jobseek.setJobseekerFullName(dto.getJobSeekerFullName());
        jobseek.setJobseekerEmail(dto.getJobSeekerEmail());
        jobseek.setUniversityName(dto.getUniversityName());
        jobseek.setEducationalStream(dto.getEducationalStream());
        jobseek.setPassoutYear(dto.getPassoutYear());
        jobseek.setResumeUrl(dto.getResumeUrl());
        jobseek.setCertificateJpg(dto.getCertificateJpg());


        return jobseekerRepo.save(jobseek);
    }

    public Jobseeker getJobseekerProfile(Long userid){
        return jobseekerRepo.findByuserId(userid)
                .orElseThrow(()-> new RuntimeException("Jobseeker not found"));
    }
}
