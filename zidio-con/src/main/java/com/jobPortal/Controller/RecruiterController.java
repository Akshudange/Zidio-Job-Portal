package com.jobPortal.Controller;

import com.jobPortal.DTD.RecruiterDTO;
import com.jobPortal.Entity.Recruiter;
import com.jobPortal.Service.RecruiterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recruiters")
public class RecruiterController {

    @Autowired
    private RecruiterService recruiterService;

    @PostMapping("/profile/{userId}")
    public ResponseEntity<Recruiter> createorUpdate(@PathVariable Long userId, @RequestBody RecruiterDTO dto){
        return ResponseEntity.ok(recruiterService.createOrUpdateProfile(userId,dto));

    }

    @GetMapping("profile/{userId}")
    public ResponseEntity<Recruiter>getRecruiterProfile(@PathVariable Long userID){
        return ResponseEntity.ok(recruiterService.getbyUserId(userID));
    }


}
