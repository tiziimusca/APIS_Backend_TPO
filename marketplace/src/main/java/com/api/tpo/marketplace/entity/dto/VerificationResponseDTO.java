package com.api.tpo.marketplace.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class VerificationResponseDTO {
    private Long verificationId;
    private Long productId;       
    private String productName;   
    private Long criticId;        
    private String criticName;    
    private String status;
    private LocalDate verificationDate;
    private String description;
}

