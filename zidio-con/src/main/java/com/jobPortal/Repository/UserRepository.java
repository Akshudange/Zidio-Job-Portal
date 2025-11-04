package com.jobPortal.Repository;


import com.jobPortal.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User>findByUserEmail(String UserEmail);
    Optional<User>findByUserName(String UserName);

}
