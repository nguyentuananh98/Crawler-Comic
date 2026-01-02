package org.example.crawler.controller;

import org.example.crawler.config.CrawlScheduler;
import org.example.crawler.domain.CrawlSite;
import org.example.crawler.repository.CrawlSiteRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/crawl-sites")
public class CrawlSiteController {
    private final CrawlSiteRepository repo;
    private final CrawlScheduler scheduler;


    public CrawlSiteController(CrawlSiteRepository repo,
                               CrawlScheduler scheduler) {
        this.repo = repo;
        this.scheduler = scheduler;
    }


    @PostMapping
    public CrawlSite create(@RequestBody CrawlSite site) {
        CrawlSite saved = repo.save(site);
        if (saved.isEnabled()) scheduler.schedule(saved);
        return saved;
    }


    @PutMapping("/{id}")
    public CrawlSite update(@PathVariable Long id,
                            @RequestBody CrawlSite site) {
        site.setId(id);
        CrawlSite saved = repo.save(site);
        scheduler.schedule(saved);
        return saved;
    }
}
