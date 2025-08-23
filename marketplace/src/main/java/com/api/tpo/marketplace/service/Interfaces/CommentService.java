package com.api.tpo.marketplace.service.Interfaces;

import java.util.List;

import com.api.tpo.marketplace.entity.Comment;

public interface CommentService {

    Comment createComent(Comment comment);

    Comment getCommentById(Long id);

    List<Comment> getAllComments();

    Comment updateComment(Long id, Comment comment);

    void deleteComment(Long id);

}
