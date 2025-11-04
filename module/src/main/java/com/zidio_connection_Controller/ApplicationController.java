package com.zidio_connection_Controller;

import com.zidio_connection_DTO.ApplicationDTO;
import com.zidio_connection_Entity.Application;
import com.zidio_connection_Enum.ApplicationStatus;
import com.zidio_connection_Service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/application")
@RequiredArgsConstructor
public class ApplicationController {

    @Autowired
    private ApplicationService appservice;

    @PostMapping("/apply/{jobseekerId}")
    public ResponseEntity<Application>apply(@PathVariable String jobseekerId, @RequestBody ApplicationDTO dto){
        return ResponseEntity.ok(appservice.apply(jobseekerId, dto));
    }

    @GetMapping("/jobseeker/{jobseekerId}")
    public ResponseEntity<List<Application>>getByJobseekerId(@PathVariable String jobseekerId){
        return ResponseEntity.ok(appservice.getByJobseekerId(jobseekerId));
    }

    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<List<Application>>getByRecruiterId(@PathVariable String recruiterId){
        return ResponseEntity.ok(appservice.getByRecruiterId(recruiterId));
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<Application>>getByJobId(@PathVariable Long jobId){
        return ResponseEntity.ok(appservice.getByJobId(jobId));
    }

    @PutMapping("/status/{id}")
    public ResponseEntity<Application>updateStatus(@PathVariable Long id, @RequestParam ApplicationStatus status){
        return ResponseEntity.ok(appservice.updateApplicationStatus(id,status));
    }



}
