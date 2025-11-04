package com.jobPortal.Service;

import com.jobPortal.DTD.RecruiterDTO;
import com.jobPortal.Entity.Recruiter;
import com.jobPortal.Repository.RecruiterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecruiterService {

    @Autowired
    private RecruiterRepository recruiterRepo;

    public Recruiter createOrUpdateProfile(Long userId, RecruiterDTO dto){

        Recruiter recruiter = new Recruiter();
        recruiter.setUserId(userId);
        recruiter.setEmail(dto.email);
        recruiter.setContactnumber(dto.contactNumber);
        recruiter.setCompanyName(dto.companyName);
        recruiter.setWebsite(dto.website);

        return recruiterRepo.save(recruiter);
    }

    public Recruiter getbyUserId(Long userId){
        return recruiterRepo.findByuserId(userId).orElseThrow(()-> new RuntimeException("Recruiter not found"));
    }

}

