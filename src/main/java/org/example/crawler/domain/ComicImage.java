package org.example.crawler.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.Instant;

@Entity
@Table(name = "comic_image")
@Data
public class ComicImage {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private Long siteId;


    @Column(columnDefinition = "TEXT", unique = true)
    private String imageUrl;


    private String s3Bucket;


    private String s3Key;


    private Instant crawledAt;
}