package com.zidio_connection_Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "loggedOut")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BlockedListedToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    private Long id;
    private LocalDateTime loggedOutAt;
    private String token;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getLoggedOutAt() {
        return loggedOutAt;
    }

    public void setLoggedOutAt(LocalDateTime loggedOutAt) {
        this.loggedOutAt = loggedOutAt;
    }
}
