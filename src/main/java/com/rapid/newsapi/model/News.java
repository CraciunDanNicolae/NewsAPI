package com.rapid.newsapi.model;


import jakarta.persistence.Entity;

import java.time.LocalDateTime;



@Entity
public class News {
    @jakarta.persistence.Id
    @jakarta.persistence.GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String date;
    @jakarta.persistence.Column(length = 2000)
    private String content;
    private String imageURL;
    private String source;
    private String link;
    public News() {}
    public News(String title, String date, String content, String imageURL, String source, String link){
        this.title = title;
        this.date = date;
        this.content = content;
        this.imageURL = imageURL;
        this.source = source;
        this.link = link;
    }

    public String getDate() {
        return date;
    }

    public String getContent() {
        return content;
    }

    public String getImageURL() {
        return imageURL;
    }

    public String getSource() {
        return source;
    }

    public String getTitle() {
        return title;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setImageURL(String imageURL) {
        this.imageURL = imageURL;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }
}
