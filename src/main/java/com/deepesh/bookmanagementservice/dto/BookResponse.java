package com.deepesh.bookmanagementservice.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private LocalDateTime createdDate;
    private LocalDateTime lastModifiedDate;
}