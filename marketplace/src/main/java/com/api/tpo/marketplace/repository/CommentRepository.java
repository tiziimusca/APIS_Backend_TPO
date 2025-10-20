package com.api.tpo.marketplace.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.api.tpo.marketplace.entity.Comment;

import jakarta.transaction.Transactional;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    // Repository methods for Comment entity

    Page<Comment> findByUser_UserId(Long userId, Pageable pageable);

    List<Comment> findByPublication_PublicationId(Long publicationId);

    @Transactional
    @Modifying
    @Query("DELETE FROM Comment c WHERE c.publication.publicationId = :publicationId")
    void deleteByPublication_PublicationId(Long publicationId);
}