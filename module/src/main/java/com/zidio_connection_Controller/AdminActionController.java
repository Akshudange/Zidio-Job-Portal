package com.zidio_connection_Controller;


import com.zidio_connection_DTO.AdminActionDto;
import com.zidio_connection_Entity.AdminActionLog;
import com.zidio_connection_Service.AdminActionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor
public class AdminActionController {

    @Autowired
    private AdminActionService adminService;

    @PostMapping("/action")
    public ResponseEntity<AdminActionLog>perform(@RequestBody AdminActionDto dto){
        return ResponseEntity.ok(adminService.perforanceAction(dto));
    }

    @GetMapping("/logs/admin/{adminId}")
    public ResponseEntity<List<AdminActionLog>>logsByAdmin(@PathVariable String adminId){
        return ResponseEntity.ok(adminService.getActionsAdmin(adminId));
    }

    @GetMapping("/logs/user/{userId}")
    public ResponseEntity<List<AdminActionLog>>logByUser(@PathVariable String userId){
        return ResponseEntity.ok(adminService.getActionByUser(userId));
    }
}
