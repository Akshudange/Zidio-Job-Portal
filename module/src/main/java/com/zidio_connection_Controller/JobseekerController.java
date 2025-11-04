package com.zidio_connection_Controller;

import com.zidio_connection_DTO.JobseekerDTO;
import com.zidio_connection_Entity.Jobseeker;
import com.zidio_connection_Service.JobseekerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class JobseekerController {

    @Autowired
    private JobseekerService jobseekerService;

    @PostMapping("/profile/{usserId}")
    public ResponseEntity<Jobseeker>createAndUpdateProfile(@PathVariable Long userId , @RequestBody JobseekerDTO dto){
        return ResponseEntity.ok(jobseekerService.createAndUpdateProfile(userId, dto));
    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<Jobseeker>getJobseekersProfile(@PathVariable Long userId){
        return ResponseEntity.ok(jobseekerService.getJobseekersProfile(userId));
    }



}
