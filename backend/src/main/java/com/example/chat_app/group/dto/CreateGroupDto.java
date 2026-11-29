package com.example.chat_app.group.dto;

public record CreateGroupDto(
        String name,
        Long createdBy
) {
}
