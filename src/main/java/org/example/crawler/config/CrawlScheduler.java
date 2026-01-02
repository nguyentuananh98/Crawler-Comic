package org.example.crawler.config;

import jakarta.annotation.PostConstruct;
import org.example.crawler.domain.CrawlSite;
import org.example.crawler.repository.CrawlSiteRepository;
import org.example.crawler.service.ComicCrawlService;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.TaskScheduler;

import java.time.Duration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;

@Configuration
public class CrawlScheduler {
    private final TaskScheduler scheduler;
    private final CrawlSiteRepository siteRepo;
    private final ComicCrawlService crawlService;


    private final Map<Long, ScheduledFuture<?>> jobs = new ConcurrentHashMap<>();


    public CrawlScheduler(TaskScheduler scheduler,
                          CrawlSiteRepository siteRepo,
                          ComicCrawlService crawlService) {
        this.scheduler = scheduler;
        this.siteRepo = siteRepo;
        this.crawlService = crawlService;
    }


    @PostConstruct
    public void init() {
        siteRepo.findByEnabledTrue().forEach(this::schedule);
    }


    public void schedule(CrawlSite site) {
        cancel(site.getId());


        ScheduledFuture<?> future = scheduler.scheduleAtFixedRate(
                () -> crawlService.crawl(site),
                Duration.ofSeconds(site.getIntervalSeconds())
        );


        jobs.put(site.getId(), future);
    }


    public void cancel(Long siteId) {
        ScheduledFuture<?> job = jobs.remove(siteId);
        if (job != null) job.cancel(false);
    }
}
