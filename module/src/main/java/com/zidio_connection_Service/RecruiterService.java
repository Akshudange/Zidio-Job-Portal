package com.zidio_connection_Service;


import com.zidio_connection_DTO.RecruiterDTO;
import com.zidio_connection_Entity.Recruiter;
import com.zidio_connection_Repository.Recruiterrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecruiterService {

    @Autowired
    private Recruiterrepository recruiterrepo;

    public Recruiter createOrUpdateRecruiterProfile(Long userId, RecruiterDTO dto){
        Recruiter recruiter = new Recruiter();

        recruiter.setRecruitername(dto.getRecruiterName());
        recruiter.setCompanyName(dto.getCompanyName());
        recruiter.setRecruiterCompanyEmail(dto.getRecruiterCompanyEmail());
        recruiter.setCompanyWebsite(dto.getCompanyWebsite());
        recruiter.setRecruiterPhone(dto.getRecruiterPhone());
        recruiter.setCompanyLocation(dto.getCompanyLocation());

        return recruiterrepo.save(recruiter);

    }

    public Recruiter update(Long userId, RecruiterDTO dto){
        Recruiter recruiter= new Recruiter();

        recruiter.setCompanyName(dto.getCompanyName());
        recruiter.setCompanyLocation(dto.getCompanyLocation());
        recruiter.setCompanyWebsite(dto.getCompanyWebsite());
        recruiter.setRecruiterPhone(dto.getRecruiterPhone());

        return recruiterrepo.save(recruiter);
    }

    public Recruiter getRecruiterProfile(Long userId){
        return recruiterrepo.findByUserId(userId).orElseThrow(()-> new RuntimeException("Recruiters not found"));
    }
}
