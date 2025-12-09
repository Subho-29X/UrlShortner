package com.example.UrlShortner.controller;

import com.example.UrlShortner.dto.UrlRequestDto;
import com.example.UrlShortner.dto.UrlResponseDto;
import com.example.UrlShortner.service.UrlService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    @PostMapping("/shorten")
    public ResponseEntity<UrlResponseDto> shorten(@RequestBody UrlRequestDto request) {
        return ResponseEntity.ok(urlService.shortenUrl(request));
    }

    @GetMapping("/r/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) {
        String originalUrl = urlService.getOriginalUrl(code);
        return ResponseEntity.status(302).location(URI.create(originalUrl)).build();
    }
}
