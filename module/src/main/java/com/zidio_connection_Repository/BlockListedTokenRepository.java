package com.zidio_connection_Repository;

import com.zidio_connection_Entity.BlockedListedToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlockListedTokenRepository extends JpaRepository<BlockedListedToken , Long> {

    boolean existsByToken(String token);
}
