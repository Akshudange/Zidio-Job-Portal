package com.jobPortal.Controller;


import com.jobPortal.DTD.JobSeekerDTO;
import com.jobPortal.Entity.Jobseeker;
import com.jobPortal.Service.JobseekerService;
import org.hibernate.boot.internal.Abstract;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.print.attribute.standard.PresentationDirection;

@RestController
@RequestMapping("api/jobseekers")
public class JobseekerController {

    @Autowired
    private JobseekerService jobseekerService;

    @PostMapping("/createProfile/{userId}")
    public ResponseEntity<Jobseeker>createJobseekerProfile(@RequestBody JobSeekerDTO dto, Long userId){
        return ResponseEntity.ok(jobseekerService.createJobseekerProfile(userId,dto));
    }

    @GetMapping
    public ResponseEntity<Jobseeker>getJobseekerProfile(@PathVariable Long userId){
        return ResponseEntity.ok(jobseekerService.getJobseekerProfile(userId));
    }
}
