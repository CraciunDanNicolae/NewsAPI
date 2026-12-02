package com.rapid.newsapi.scrapper;


import com.rapid.newsapi.model.News;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class NewsScrapper {

    public List<News> getNews(){
        List<News> news = new ArrayList<News>();
        try{
            Document doc = Jsoup.connect("https://www.fcrapid.ro/categorie/stiri/")
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
                    .header("Accept-Language", "ro-RO,ro;q=0.9,en;q=0.8")
                    .header("Connection", "keep-alive")
                    .header("Referer", "https://www.google.com")
                    .header("Upgrade-Insecure-Requests", "1")
                    .header("Cache-Control", "max-age=0")
                    .followRedirects(true)
                    .ignoreHttpErrors(true)
                    .timeout(30000)
                    .get();

            System.out.println("Status: " + doc.connection().response().statusCode());
            System.out.println("Body preview: " + doc.body().text().substring(0, 200));
            Elements rows = (Elements) doc.select("div.elementor-post__card");
            System.out.println("Carduri găsite: " + rows.size());
            for(Element row : rows){
                String link = row.select("a.elementor-post__thumbnail__link").attr("href");
                String title = row.select("h3.elementor-post__title").text();
                String content = row.select("div.elementor-post__excerpt").text();
                String imageURL = row.select("div.elementor-post__thumbnail img").attr("data-src");
                String date = row.select("div.elementor-post__meta-data span.elementor-post-date").text();
                news.add(new News(title,date,content,imageURL,"fcrapid.ro",link));
            }
            return news;
        }
        catch (IOException e){
            System.out.println("Problema la pachetul de JSOUP: " + e.getMessage());
            return new ArrayList<News>();
        }


    }
}
