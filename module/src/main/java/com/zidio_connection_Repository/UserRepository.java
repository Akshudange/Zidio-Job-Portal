package com.zidio_connection_Repository;

import com.zidio_connection_Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User>findByUserName(String userName);
    Optional<User>findByUserEmail(String userEmail);
    Optional<User>findByResetToken(String resettoken);
}
