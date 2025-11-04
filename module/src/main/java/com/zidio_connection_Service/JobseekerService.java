package com.zidio_connection_Service;


import com.zidio_connection_DTO.JobseekerDTO;
import com.zidio_connection_Entity.Jobseeker;
import com.zidio_connection_Repository.JobseekerRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class JobseekerService {

    @Autowired
    private JobseekerRepository jobseekerRepo;

    public Jobseeker createAndUpdateProfile(Long userId, JobseekerDTO dto){

        Jobseeker emp = new Jobseeker();
        emp.setUserId(userId);
        emp.setUserName(dto.getUserName());
        emp.setUserEmail(dto.getUserEmail());
        emp.setCollageName(dto.getCollageName());
        emp.setCourseName(dto.getCourseName());
        emp.setSkills(dto.getSkills());
        emp.setPassoutYear(dto.getPassoutYear());
        emp.setCertificateImage(dto.getCertificateImage());
        emp.setResumeUrl(dto.getResumeUrl());

        return jobseekerRepo.save(emp);
    }

    public Jobseeker getJobseekersProfile(Long userId){
        return jobseekerRepo.findByUserId(userId).orElseThrow(()-> new RuntimeException("Jobseekers  are not found"));
    }
}
