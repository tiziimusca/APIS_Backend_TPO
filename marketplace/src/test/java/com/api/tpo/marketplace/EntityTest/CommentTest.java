package com.api.tpo.marketplace.EntityTest;


import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import com.api.tpo.marketplace.entity.Comment;
import com.api.tpo.marketplace.entity.Publication;
import com.api.tpo.marketplace.entity.User;

class CommentTest {

    @Test
    void testConstructorsAndGettersSetters() {
        Publication pub = new Publication();
        pub.setPublicationId(1L);

        User user = new User();
        user.setUserId(1L);

        Comment comment = new Comment();
        comment.setCommentId(10L);
        comment.setPublication(pub);
        comment.setUser(user);
        comment.setDescription("Obra magnífica");
        comment.setCommentDate(LocalDate.of(2025, 1, 1));

        assertEquals(10L, comment.getCommentId());
        assertEquals(pub, comment.getPublication());
        assertEquals(user, comment.getUser());
        assertEquals("Obra magnífica", comment.getDescription());
        assertEquals(LocalDate.of(2025, 1, 1), comment.getCommentDate());
    }

    @Test
    void testAllArgsConstructor() {
        Publication pub = new Publication();
        User user = new User();

        Comment comment = new Comment(
                20L,
                pub,
                "Muy interesante",
                LocalDate.of(2024, 12, 31),
                user
        );

        assertEquals(20L, comment.getCommentId());
        assertEquals("Muy interesante", comment.getDescription());
    }
}
