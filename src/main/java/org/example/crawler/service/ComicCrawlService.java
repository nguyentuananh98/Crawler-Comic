package org.example.crawler.service;


import lombok.RequiredArgsConstructor;
import org.example.crawler.domain.ComicImage;
import org.example.crawler.domain.CrawlSite;
import org.example.crawler.repository.ComicImageRepository;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ComicCrawlService {
    private final ComicImageRepository imageRepo;
    private final S3StorageService storageService;

    @Transactional
    public void crawl(CrawlSite site) {
        try {
            Document doc = Jsoup.connect(site.getSiteUrl())
                    .timeout(10_000)
                    .get();


            Elements images = doc.select(site.getImageSelector());


            for (Element img : images) {
                String imageUrl = img.absUrl("src");


                if (imageRepo.existsByImageUrl(imageUrl)) {
                    continue;
                }


                byte[] bytes = Jsoup.connect(imageUrl)
                        .ignoreContentType(true)
                        .execute()
                        .bodyAsBytes();


                String key = "comic/" + site.getId() + "/" + UUID.randomUUID() + ".jpg";


                storageService.upload(bytes, key);


                ComicImage entity = new ComicImage();
                entity.setSiteId(site.getId());
                entity.setImageUrl(imageUrl);
                entity.setS3Bucket("comic-datalake");
                entity.setS3Key(key);
                entity.setCrawledAt(Instant.now());

                System.out.println("SiteId: " + site.getId());
                System.out.println("ImageUrl: " + imageUrl.length());
                System.out.println("key: " + key.length());
                System.out.println("CrawledAt: " + entity.getCrawledAt().toString().length());


                imageRepo.save(entity);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
