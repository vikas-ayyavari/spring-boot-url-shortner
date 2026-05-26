package com.project1.spring_boot_url_shortner.domain.models;

import java.io.Serializable;

public record ShortUrlDto(Long id, String shortKey,
                          String originalURL, Boolean isPrivate, java.time.LocalDateTime expiresAt,
                          UserDto createdBy, Long clickCount,
                          java.time.LocalDateTime createdAt) implements Serializable {

}
