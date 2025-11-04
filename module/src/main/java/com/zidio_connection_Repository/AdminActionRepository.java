package com.zidio_connection_Repository;

import com.zidio_connection_Entity.AdminActionLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AdminActionRepository extends JpaRepository<AdminActionLog , Long> {

    List<AdminActionLog>findByAdminId(String adminId);
    List<AdminActionLog> findByTargetUserId(String targetUserId);

}
