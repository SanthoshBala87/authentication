package com.balasanthosh.enterpriseauthentication.repository;

import com.balasanthosh.enterpriseauthentication.entity.RevokeAccessToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RevokeAccessTokenRepository extends JpaRepository<RevokeAccessToken, Long> {
    boolean existsByAccessTokenId(String accessTokenId);
}
