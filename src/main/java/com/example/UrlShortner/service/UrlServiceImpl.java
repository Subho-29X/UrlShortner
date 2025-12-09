package com.example.UrlShortner.service;

import com.example.UrlShortner.dto.UrlRequestDto;
import com.example.UrlShortner.dto.UrlResponseDto;
import com.example.UrlShortner.entity.Url;
import com.example.UrlShortner.repository.UrlRepository;
import com.example.UrlShortner.util.UrlGenerator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class UrlServiceImpl implements UrlService {

    private final UrlRepository urlRepository;

    @Override
    public UrlResponseDto shortenUrl(UrlRequestDto request) {

        String shortCode = UrlGenerator.generateCode();

        Url url = Url.builder()
                .originalUrl(request.getOriginalUrl())
                .shortCode(shortCode)
                .createdAt(LocalDateTime.now())
                .expiresAt(request.getExpiresIn() != null
                        ? LocalDateTime.now().plusSeconds(request.getExpiresIn())
                        : null)
                .build();

        urlRepository.save(url);

        return new UrlResponseDto("http://localhost:8080/r/" + shortCode);
    }

    @Override
    public String getOriginalUrl(String shortCode) {
        Url url = urlRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new RuntimeException("Short URL not found"));

        if (url.getExpiresAt() != null && url.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Short URL has expired");
        }

        return url.getOriginalUrl();
    }
}
