package com.pranathi.photoblg.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Photo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String story;

    private String category;
    private String imagePath;
    private int likeCount;
    private int viewCount;
    private LocalDateTime createdAt;
}