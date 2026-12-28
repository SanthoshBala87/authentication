package com.balasanthosh.enterpriseauthentication.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@Entity
@Table(name = "revoked_access_tokens")
public class RevokeAccessToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "revoked_access_token_id", nullable = false, unique = true)
    private String accessTokenId;

    @Column(name = "revoked_at", nullable = false)
    private Instant revokedAt = Instant.now();

}
