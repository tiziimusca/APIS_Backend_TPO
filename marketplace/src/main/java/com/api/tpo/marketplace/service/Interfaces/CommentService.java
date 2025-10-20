package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.api.tpo.marketplace.entity.Comment;
import com.api.tpo.marketplace.entity.dto.CommentRequestDTO;
import com.api.tpo.marketplace.entity.dto.CommentResponseDTO;

public interface CommentService {

    CommentResponseDTO createComment(CommentRequestDTO comment);

    CommentResponseDTO getCommentById(Long id);

    Page<CommentResponseDTO> getAllComments(Pageable pageable);

    CommentResponseDTO updateComment(Long id, CommentRequestDTO comment);

    void deleteComment(Long id);

    Comment getCommentEntityById(Long id);

    Page<CommentResponseDTO> getCommentsByUserId(Long userId, Pageable pageable);
    
    List<CommentResponseDTO> getCommentsByPublicationId(Long publicationId);

    void deleteCommentsByPublicationId(Long publicationId);

}
