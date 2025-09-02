package com.api.tpo.marketplace.entity.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommentRequestDTO {
    private Long publicationId;
    private String description;
    private LocalDate commentDate;
    private Long userId;
}
