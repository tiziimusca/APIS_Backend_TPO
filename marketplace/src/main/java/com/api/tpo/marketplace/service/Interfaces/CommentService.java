package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.dto.CommentRequestDTO;
import com.api.tpo.marketplace.entity.dto.CommentResponseDTO;

public interface CommentService {

    CommentResponseDTO createComment(CommentRequestDTO comment);

    CommentResponseDTO getCommentById(Long id);

    List<CommentResponseDTO> getAllComments();

    CommentResponseDTO updateComment(Long id, CommentRequestDTO comment);

    void deleteComment(Long id);

}
