package com.example.UrlShortner.dto;

import lombok.Data;

@Data
public class UrlRequestDto {
    private String originalUrl;
    private Long expiresIn; // seconds (optional)
}
