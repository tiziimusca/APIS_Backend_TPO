package com.api.tpo.marketplace.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Comment")

public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long commentId;

    @Column(name = "publicationId", nullable = false, length = 100)
    private Long publicationId;

    @Column(name = "description", nullable = false, length = 255)
    private String description;

    @Column(name = "commentDate", nullable = false)
    private Date commentDate;
    
    @Column(name = "userId", nullable = false)
    private Long userId;

}
