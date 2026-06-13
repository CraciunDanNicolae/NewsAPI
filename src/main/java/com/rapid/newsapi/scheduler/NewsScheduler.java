package com.rapid.newsapi.scheduler;

import com.rapid.newsapi.service.NewsService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class NewsScheduler {
    private NewsService service;
    NewsScheduler(NewsService service){this.service = service;}


    @Scheduled(fixedRate = 43200000)
    public void resetNews(){
        service.saveNews();
    }
}
