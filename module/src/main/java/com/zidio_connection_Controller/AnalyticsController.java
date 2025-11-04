package com.zidio_connection_Controller;

import com.zidio_connection_DTO.ApplicationStatusDTO;
import com.zidio_connection_DTO.JobStatusDTO;
import com.zidio_connection_DTO.UserStatusDTO;
import com.zidio_connection_Service.AnalyticsService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticSevice;


    @GetMapping("/users")
    public ResponseEntity<UserStatusDTO>userStatus(){
        return ResponseEntity.ok(analyticSevice.fetchUserStatus());
    }

    @GetMapping("/jobs")
    public ResponseEntity<JobStatusDTO>jobStatus(){
        return ResponseEntity.ok(analyticSevice.fetchJobStatus());
    }

    @GetMapping("/applications")
    public ResponseEntity<ApplicationStatusDTO>applicationStatus(){
        return ResponseEntity.ok(analyticSevice.fetchApplicationStatus());
    }
    @GetMapping("/courses")
    public ResponseEntity<CourseStatusDTO>getCourseStatus(){
        return ResponseEntity.ok(analyticSevice.fetchCourseStatus());
    }
    @GetMapping("/subscritions")
    public ResponseEntity<SubscriptionStatusDTO>getSubscriptionStatus(){
        return ResponseEntity.ok(analyticSevice.fetchSubsritionStatus());
    }


}
