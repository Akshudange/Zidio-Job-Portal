package com.zidio_connection_Controller;


import com.zidio_connection_DTO.RecruiterDTO;
import com.zidio_connection_Entity.Recruiter;
import com.zidio_connection_Service.RecruiterService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
@RequiredArgsConstructor
public class RecruiterController {

 @Autowired
    private RecruiterService recruiterService;

 @PostMapping("/profile/{userId}")
    public ResponseEntity<Recruiter>createOrUpdate(Long userId, RecruiterDTO dto){
     return ResponseEntity.ok(recruiterService.createOrUpdateRecruiterProfile(userId,dto));
 }

 @PutMapping("/recruiterProfile/{userId}")
    public ResponseEntity<Recruiter>updateProfile(Long userId, RecruiterDTO dto){
     return ResponseEntity.ok(recruiterService.update(userId,dto));
 }

 @GetMapping("/recruiterProfile/{userId}")
    public ResponseEntity<Recruiter>getRecruiterProfile(Long userId){
     return ResponseEntity.ok(recruiterService.getRecruiterProfile(userId));
 }
}
