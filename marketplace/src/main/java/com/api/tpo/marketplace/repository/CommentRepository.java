package com.api.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Comment;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long>{
    // Repository methods for Comment entity
}