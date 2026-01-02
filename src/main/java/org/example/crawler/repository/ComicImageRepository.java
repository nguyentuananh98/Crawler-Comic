package org.example.crawler.repository;

import org.example.crawler.domain.ComicImage;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComicImageRepository extends JpaRepository<ComicImage, Integer> {
    boolean existsByImageUrl(String imageUrl);
}
