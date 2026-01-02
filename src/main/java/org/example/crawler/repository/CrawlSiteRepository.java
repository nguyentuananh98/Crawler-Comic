package org.example.crawler.repository;

import org.example.crawler.domain.CrawlSite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CrawlSiteRepository extends JpaRepository<CrawlSite, Integer> {
    List<CrawlSite> findByEnabledTrue();
}
