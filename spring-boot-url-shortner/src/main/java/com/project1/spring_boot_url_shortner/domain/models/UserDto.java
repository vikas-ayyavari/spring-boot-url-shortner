package com.project1.spring_boot_url_shortner.domain.models;

import java.io.Serializable;

public record UserDto(Long id, String name) implements Serializable {
}
