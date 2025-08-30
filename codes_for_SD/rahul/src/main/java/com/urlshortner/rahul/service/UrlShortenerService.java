package com.urlshortner.rahul.service;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class UrlShortenerService {
    private static final String BASE_URL = "http://localhost:8080/";
    private static final String CHAR_SET = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    private Map<String , String> map = new HashMap<>();

    private Random random = new Random();

    // generate 6 digit random code
    private String shorten(int length){
        StringBuilder code = new StringBuilder();
        for (int i = 0 ; i < length ; i++){
            int idx = random.nextInt(CHAR_SET.length());
            code.append(CHAR_SET.charAt(idx));
        }
        return code.toString();
    }

    // shorten URL
    public String shorten(String longUrl){
        String code = shorten(6);
        while (map.containsKey(code)){
            code = shorten(6); // to handle the collisions
        }
        map.put(code,longUrl);
        return BASE_URL+code;
    }

    // expand URL
    public String expand(String code){
        return map.get(code);
    }
}
