package com.balasanthosh.enterpriseauthentication.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "refresh_tokens")
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "hashed_refresh_token", nullable = false, unique = true)
    private String hashedRefreshToken;

    @ManyToOne(fetch=FetchType.LAZY,optional=false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name = "is_used", nullable = false)
    private boolean isUsed;

    @Column(name = "expiry_at", nullable = false)
    private Instant expiration;

}
