package com.zidio_connection_Service;


import com.zidio_connection_DTO.AdminActionDto;
import com.zidio_connection_Entity.AdminActionLog;
import com.zidio_connection_Repository.AdminActionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminActionService {

    @Autowired
    private AdminActionRepository adminActionRepo;

    public AdminActionLog perforanceAction(AdminActionDto dto) {

        AdminActionLog admin = new AdminActionLog();

        admin.setAdminId(dto.getAdminId());
        admin.setTargetUserId(dto.getTargterUserId());
        admin.setAction(dto.getAction());
        admin.setTimeStamp(LocalDateTime.now());

        return adminActionRepo.save(admin);

    }

    public List<AdminActionLog>getActionsAdmin(String adminId){
        return adminActionRepo.findByAdminId(adminId);
    }

    public List<AdminActionLog>getActionByUser(String targetUserId){
        return adminActionRepo.findByTargetUserId(targetUserId);
    }
}
