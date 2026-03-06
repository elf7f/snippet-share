package dev.wenzy.snippetshare.dto;

import java.time.LocalDateTime;

public record GetSnippetResponse(
        String title,
        String content,
        String language,
        Long viewCount,
        LocalDateTime createdAt,
        LocalDateTime expiresAt,
        boolean expired
) {
}
