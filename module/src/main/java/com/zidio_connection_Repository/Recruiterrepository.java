package com.zidio_connection_Repository;

import com.zidio_connection_Entity.Recruiter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface Recruiterrepository extends JpaRepository<Recruiter,Long> {
    Optional<Recruiter>findByUserId(Long userId);



}
