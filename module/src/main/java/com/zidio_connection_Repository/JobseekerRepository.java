package com.zidio_connection_Repository;

import com.zidio_connection_Entity.Jobseeker;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JobseekerRepository extends JpaRepository<Jobseeker, Long> {

    Optional<Jobseeker>findByUserId(Long userId);


}
