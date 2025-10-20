package com.api.tpo.marketplace.entity.dto;

import java.time.LocalDate;

import com.api.tpo.marketplace.entity.Role;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommentResponseDTO {
    private Long commentId;
    private String description;
    private LocalDate commentDate;
    private Long userId;
    private String userName;
    private Role userRole;
    private Long publicationId;
}