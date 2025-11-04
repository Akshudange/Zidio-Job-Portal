package com.zidio_connection_Controller;

import com.zidio_connection_DTO.JobPostDTO;
import com.zidio_connection_Entity.JobPost;
import com.zidio_connection_Enum.JobType;
import com.zidio_connection_Service.JobPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/jobs")
@RequiredArgsConstructor
public class JobPostController {

    @Autowired
    private JobPostService jobPostService;

    // Create a job
    @PostMapping("/post/{recruiterId}")
    public ResponseEntity<JobPost> postJob(@PathVariable Long recruiterId, @RequestBody JobPostDTO dto) {
        return ResponseEntity.ok(jobPostService.createJob(recruiterId, dto));
    }

    // Get all jobs
    @GetMapping("/all")
    public ResponseEntity<List<JobPost>> getAllJob() {
        return ResponseEntity.ok(jobPostService.getAllJob());
    }

    // Get jobs by recruiter
    @GetMapping("/recruiter/{recruiterId}")
    public ResponseEntity<List<JobPost>> getByRecruiter(@PathVariable Long recruiterId) {
        return ResponseEntity.ok(jobPostService.getJobByRecruiter(recruiterId));
    }

    // Get jobs by title
    @GetMapping("/search/title/{jobTitle}")
    public ResponseEntity<List<JobPost>> getByJobTitle(@PathVariable String jobTitle) {
        return ResponseEntity.ok(jobPostService.getJobByJobTitle(jobTitle));
    }

    // Get jobs by type (string-to-enum conversion)
    @GetMapping("/search/type/{jobType}")
    public ResponseEntity<List<JobPost>> getByJobType(@PathVariable String jobType) {
        JobType type;
        try {
            type = JobType.valueOf(jobType.toUpperCase());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build(); // invalid type
        }
        return ResponseEntity.ok(jobPostService.getJobByJobType(type));
    }

    // Get jobs by company name
    @GetMapping("/search/company/{companyName}")
    public ResponseEntity<List<JobPost>> getByCompanyName(@PathVariable String companyName) {
        return ResponseEntity.ok(jobPostService.searchJobByCompanyName(companyName));
    }

    // Get job by ID
    @GetMapping("/{id}")
    public ResponseEntity<JobPost> getById(@PathVariable Long id) {
        JobPost job = jobPostService.searchJobByJobId(id);
        if (job == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(job);
    }
}
