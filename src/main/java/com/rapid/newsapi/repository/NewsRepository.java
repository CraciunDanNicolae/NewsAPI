package com.rapid.newsapi.repository;


import com.rapid.newsapi.model.News;
import org.springframework.data.jpa.repository.JpaRepository;

public interface NewsRepository extends JpaRepository<News, Long> {

}
