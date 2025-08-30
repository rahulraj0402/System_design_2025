package com.urlshortner.rahul.controller;

import com.urlshortner.rahul.dto.UrlRequest;
import com.urlshortner.rahul.service.UrlShortenerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class UrlShortenerController {
    @Autowired
    private UrlShortenerService urlShortenerService;

    @PostMapping("/shorten")
    public ResponseEntity<String> shortenUrl(@RequestBody UrlRequest urlRequest){
        String shortUrl = urlShortenerService.shorten(urlRequest.getLongUrl());
        return ResponseEntity.ok(shortUrl);
    }

//    @GetMapping("/{shortCode}")
//    public ResponseEntity<Void> redirectToUrl(@PathVariable String shortCode) {
//        String longUrl = urlShortenerService.expand(shortCode);
//        if (longUrl != null) {
//            return ResponseEntity.status(HttpStatus.FOUND) // 302 redirect
//                    .location(URI.create(longUrl))
//                    .build();
//        } else {
//            return ResponseEntity.notFound().build();
//        }
//    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code){
        String longUrl = urlShortenerService.expand(code);
        if (longUrl == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(302).header("Location", longUrl).build();
    }


}
