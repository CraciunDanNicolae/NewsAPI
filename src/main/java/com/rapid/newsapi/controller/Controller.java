package com.rapid.newsapi.controller;


import com.rapid.newsapi.model.News;
import com.rapid.newsapi.service.NewsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class Controller {
    private NewsService service;
    public Controller(NewsService service){this.service = service;}

    @GetMapping("/news")
    public List<News> getNews(){return service.getNews();}
}
