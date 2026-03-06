package dev.wenzy.snippetshare.dto;

import java.time.LocalDateTime;

public record CreateSnippetResponse(
        Long id,
        String shortCode,
        String shareUrl,
        LocalDateTime expiresAt,
        LocalDateTime createdAt
) {
}
