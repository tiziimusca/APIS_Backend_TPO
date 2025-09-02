package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.stereotype.Service;

import com.api.tpo.marketplace.entity.Comment;
import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.CommentRequestDTO;
import com.api.tpo.marketplace.entity.dto.CommentResponseDTO;
import com.api.tpo.marketplace.repository.CommentRepository;
import com.api.tpo.marketplace.repository.PublicationRepository;
import com.api.tpo.marketplace.repository.UserRepository;
import com.api.tpo.marketplace.service.Interfaces.CommentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {

    private final CommentRepository commentRepository;
    private final PublicationRepository publicationRepository;
    private final UserRepository userRepository;

    @Override
    public CommentResponseDTO createComment(CommentRequestDTO dto) {
        Comment comment = new Comment();
        comment.setDescription(dto.getDescription());
        comment.setCommentDate(dto.getCommentDate());
        
        Publication publication = publicationRepository.findById(dto.getPublicationId())
                .orElseThrow(() -> new RuntimeException("Publication not found"));
        comment.setPublication(publication);

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        comment.setUser(user);

        Comment saved = commentRepository.save(comment);
        return mapToResponse(saved);

    }

 @Override
    public CommentResponseDTO getCommentById(Long id) {
        return commentRepository.findById(id)
                .map(this::mapToResponse)
                .orElse(null);
    }


    @Override
    public List<CommentResponseDTO> getAllComments() {
        return commentRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

 @Override
    public CommentResponseDTO updateComment(Long id, CommentRequestDTO dto) {
        return commentRepository.findById(id).map(existing -> {
            existing.setDescription(dto.getDescription());
            existing.setCommentDate(dto.getCommentDate());

            Comment updated = commentRepository.save(existing);
            return mapToResponse(updated);
        }).orElse(null);
    }

    @Override
    public void deleteComment(Long id) {
        if (commentRepository.existsById(id)) {
            commentRepository.deleteById(id);
        }
    }

private CommentResponseDTO mapToResponse(Comment comment) {
        CommentResponseDTO dto = new CommentResponseDTO();
        dto.setCommentId(comment.getCommentId());
        dto.setDescription(comment.getDescription());
        dto.setCommentDate(comment.getCommentDate());

        if (comment.getPublication() != null) {
            dto.setPublicationId(comment.getPublication().getPublicationId());
        }

        if (comment.getUser() != null) {
            dto.setUserName(comment.getUser().getName() + " " + comment.getUser().getSurname());
        }

        return dto;
    }
}
