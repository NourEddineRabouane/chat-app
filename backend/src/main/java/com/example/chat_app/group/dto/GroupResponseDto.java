package com.example.chat_app.group.dto;

import java.time.Instant;

public record GroupResponseDto(
        Long Id,
        String name,
        Instant createdAT,
        Long createdBy
) {

}