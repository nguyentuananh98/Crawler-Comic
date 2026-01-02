package org.example.crawler.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "crawl_site")
@Data
public class CrawlSite {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private String siteUrl;


    private String imageSelector;

    private long intervalSeconds;


    private boolean enabled;
}
