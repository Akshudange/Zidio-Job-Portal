package com.zidio_connection_Repository;

import com.zidio_connection_Entity.SubcriptionPlan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SubPlanRepository extends JpaRepository<SubcriptionPlan, Long> {
}
