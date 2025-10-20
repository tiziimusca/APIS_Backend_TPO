package com.api.tpo.marketplace.service.Implementations;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.api.tpo.marketplace.entity.Comment;
import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.User;
import com.api.tpo.marketplace.entity.dto.CommentRequestDTO;
import com.api.tpo.marketplace.entity.dto.CommentResponseDTO;
import com.api.tpo.marketplace.exceptions.ResourceNotFoundException;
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
                .orElseThrow(
                        () -> new ResourceNotFoundException("Publication not found with id " + dto.getPublicationId()));
        comment.setPublication(publication);

        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + dto.getUserId()));
        comment.setUser(user);

        if (dto.getCommentDate() != null && dto.getCommentDate().isAfter(java.time.LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Comment date cannot be in the future.");
        }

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
    public Page<CommentResponseDTO> getAllComments(Pageable pageable) {
        return commentRepository.findAll(pageable).map(this::mapToResponse);
    }

    @Override
    public CommentResponseDTO updateComment(Long id, CommentRequestDTO dto) {
        if (dto.getCommentDate() != null && dto.getCommentDate().isAfter(java.time.LocalDate.now())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Comment date cannot be in the future.");
        }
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
            dto.setUserId(comment.getUser().getUserId());
            dto.setUserName(comment.getUser().getName() + " " + comment.getUser().getSurname());
            dto.setUserRole(comment.getUser().getRole());
        }

        return dto;
    }

    public Comment getCommentEntityById(Long id) {
        return commentRepository.findById(id).orElse(null);
    }

    @Override
    public Page<CommentResponseDTO> getCommentsByUserId(Long userId, Pageable pageable) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id " + userId);
        }
        return commentRepository.findByUser_UserId(userId, pageable).map(this::mapToResponse);
    }

    public List<CommentResponseDTO> getCommentsByPublicationId(Long publicationId) {
        List<Comment> comments = commentRepository.findByPublication_PublicationId(publicationId);
        return comments.stream()
                .map(this::mapToResponse)
                .toList();
    }

    public void deleteCommentsByPublicationId(Long publicationId) {
        commentRepository.deleteByPublication_PublicationId(publicationId);
    }
}
