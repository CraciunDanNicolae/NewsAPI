package com.rapid.newsapi.service;

import com.rapid.newsapi.model.News;
import com.rapid.newsapi.repository.NewsRepository;
import com.rapid.newsapi.scrapper.NewsScrapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NewsService {
    private final NewsScrapper scrapper;
    private final NewsRepository repository;
    public NewsService(NewsScrapper scrapper, NewsRepository repository){
        this.scrapper = scrapper;
        this.repository = repository;}

    public void saveNews(){
        List<News> news = scrapper.getNews();
        repository.deleteAll();
        repository.saveAll(news);
    }
    public List<News> getNews(){
        return repository.findAll();
    }
}
