package com.example.UrlShortner.service;

import com.example.UrlShortner.dto.UrlRequestDto;
import com.example.UrlShortner.dto.UrlResponseDto;

public interface UrlService {
    UrlResponseDto shortenUrl(UrlRequestDto request);
    String getOriginalUrl(String shortCode);
}
