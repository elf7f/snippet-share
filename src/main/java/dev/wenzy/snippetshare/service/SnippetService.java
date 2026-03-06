package dev.wenzy.snippetshare.service;

import dev.wenzy.snippetshare.dto.CreateSnippetRequest;
import dev.wenzy.snippetshare.exception.InvalidExpireOptionException;
import dev.wenzy.snippetshare.exception.InvalidLanguageException;
import dev.wenzy.snippetshare.exception.SnippetExpiredException;
import dev.wenzy.snippetshare.exception.SnippetNotFoundException;
import dev.wenzy.snippetshare.model.Snippet;
import dev.wenzy.snippetshare.repository.SnippetRepository;
import dev.wenzy.snippetshare.util.ShortCodeGenerator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Set;

@Service
public class SnippetService {

    private static final Set<String> ALLOWED_LANGUAGES = Set.of("text", "java", "python", "javascript", "sql", "json");
    private static final int MAX_SHORT_CODE_RETRIES = 10;

    private final SnippetRepository snippetRepository;
    private final ShortCodeGenerator shortCodeGenerator;

    public SnippetService(SnippetRepository snippetRepository, ShortCodeGenerator shortCodeGenerator) {
        this.snippetRepository = snippetRepository;
        this.shortCodeGenerator = shortCodeGenerator;
    }

    @Transactional
    public Snippet createSnippet(CreateSnippetRequest request) {
        String language = normalizeLanguage(request.getLanguage());

        Snippet snippet = new Snippet();
        snippet.setTitle(normalizeTitle(request.getTitle()));
        snippet.setContent(request.getContent().trim());
        snippet.setLanguage(language);
        snippet.setExpiresAt(calculateExpiresAt(request.getExpireIn()));
        snippet.setShortCode(generateUniqueShortCode());

        return snippetRepository.save(snippet);
    }

    @Transactional
    public Snippet getActiveSnippet(String shortCode, boolean increaseViewCount) {
        Snippet snippet = snippetRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new SnippetNotFoundException(shortCode));

        if (snippet.isExpired(LocalDateTime.now())) {
            throw new SnippetExpiredException(shortCode);
        }

        if (increaseViewCount) {
            snippet.incrementViewCount();
            snippetRepository.save(snippet);
        }

        return snippet;
    }

    @Transactional(readOnly = true)
    public Snippet getSnippetEvenIfExpired(String shortCode) {
        return snippetRepository.findByShortCode(shortCode)
                .orElseThrow(() -> new SnippetNotFoundException(shortCode));
    }

    private String normalizeLanguage(String language) {
        String normalized = language == null || language.isBlank() ? "text" : language.toLowerCase(Locale.ROOT).trim();
        if (!ALLOWED_LANGUAGES.contains(normalized)) {
            throw new InvalidLanguageException(language);
        }
        return normalized;
    }

    private String normalizeTitle(String title) {
        if (title == null) {
            return null;
        }
        String trimmed = title.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }

    private LocalDateTime calculateExpiresAt(String expireIn) {
        String normalized = expireIn == null || expireIn.isBlank() ? "never" : expireIn.trim().toLowerCase(Locale.ROOT);
        return switch (normalized) {
            case "10m" -> LocalDateTime.now().plusMinutes(10);
            case "1h" -> LocalDateTime.now().plusHours(1);
            case "1d" -> LocalDateTime.now().plusDays(1);
            case "7d" -> LocalDateTime.now().plusDays(7);
            case "never" -> null;
            default -> throw new InvalidExpireOptionException(expireIn);
        };
    }

    private String generateUniqueShortCode() {
        for (int i = 0; i < MAX_SHORT_CODE_RETRIES; i++) {
            String code = shortCodeGenerator.generate();
            if (!snippetRepository.existsByShortCode(code)) {
                return code;
            }
        }
        throw new IllegalStateException("Unable to generate unique short code after retries");
    }
}
