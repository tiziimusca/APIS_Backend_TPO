package com.api.tpo.marketplace.controllers;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.controllers.config.JwtService;
import com.api.tpo.marketplace.entity.Comment;
import com.api.tpo.marketplace.entity.dto.CommentRequestDTO;
import com.api.tpo.marketplace.entity.dto.CommentResponseDTO;
import com.api.tpo.marketplace.service.Interfaces.CommentService;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @Autowired
    private JwtService jwtService;

    @PostMapping
    public ResponseEntity<CommentResponseDTO> createComment(@RequestBody CommentRequestDTO dto) {
        CommentResponseDTO created = commentService.createComment(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CommentResponseDTO> getCommentById(@PathVariable Long id) {
        CommentResponseDTO dto = commentService.getCommentById(id);
        if (dto != null) {
            return ResponseEntity.ok(dto);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping
    public ResponseEntity<Page<CommentResponseDTO>> getAllComments(Pageable pageable) {
        return ResponseEntity.ok(commentService.getAllComments(pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CommentResponseDTO> updateComment(
            @PathVariable Long id,
            @RequestBody CommentRequestDTO dto,
            @RequestHeader("Authorization") String token) {

        String jwt = token.replace("Bearer ", "");
        Long userIdFromToken = jwtService.extractUserId(jwt);
        String roleFromToken = jwtService.extractUserRole(jwt);

        Comment existingComment = commentService.getCommentEntityById(id);
        if (existingComment == null) {
            return ResponseEntity.notFound().build();
        }

        Long commentOwnerId = existingComment.getUser().getUserId();

        if (!commentOwnerId.equals(userIdFromToken) && !roleFromToken.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }

        CommentResponseDTO updated = commentService.updateComment(id, dto);
        if (updated != null) {
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteComment(@PathVariable Long id) {

        commentService.deleteComment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<Page<CommentResponseDTO>> getCommentsByUserId(
            @PathVariable Long userId,
            Pageable pageable) {
        Page<CommentResponseDTO> comments = commentService.getCommentsByUserId(userId, pageable);
        return ResponseEntity.ok(comments);
    }

    @GetMapping("/publication/{publicationId}")
    public ResponseEntity<List<CommentResponseDTO>> getCommentsByPublicationId(@PathVariable Long publicationId) {
        List<CommentResponseDTO> comments = commentService.getCommentsByPublicationId(publicationId);
        return ResponseEntity.ok(comments);
    }

    @DeleteMapping("/publication/{publicationId}")
    public ResponseEntity<Void> deleteCommentsByPublicationId(@PathVariable Long publicationId) {
        commentService.deleteCommentsByPublicationId(publicationId);
        return ResponseEntity.noContent().build();
    }

}
