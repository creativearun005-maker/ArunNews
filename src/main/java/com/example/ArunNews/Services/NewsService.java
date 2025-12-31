package com.example.ArunNews.Services;

import com.example.ArunNews.dto.NewsResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;


@Service
public class NewsService
{
    @Autowired
    RestTemplate restTemplate;

    String baseurl = "https://newsapi.org/v2/top-headlines";
    public NewsResponse getNewsByCountry(String country, String apiKey)
    {

        String url = prepareurl(baseurl,country,apiKey);
        return restTemplate.getForObject(url, NewsResponse.class);

    }
    private String prepareurl(String baseurl, String country, String apiKey)
    {
        return baseurl + "?country="+country+"&category=business&apiKey="+apiKey;
    }
}
