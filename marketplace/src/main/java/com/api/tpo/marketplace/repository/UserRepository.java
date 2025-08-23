package com.api.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // Repository methods for Author entity
}
