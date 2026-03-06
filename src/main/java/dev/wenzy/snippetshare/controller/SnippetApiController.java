package dev.wenzy.snippetshare.controller;

import dev.wenzy.snippetshare.dto.CreateSnippetRequest;
import dev.wenzy.snippetshare.dto.CreateSnippetResponse;
import dev.wenzy.snippetshare.dto.GetSnippetResponse;
import dev.wenzy.snippetshare.model.Snippet;
import dev.wenzy.snippetshare.service.SnippetService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/snippets")
public class SnippetApiController {

    private final SnippetService snippetService;

    public SnippetApiController(SnippetService snippetService) {
        this.snippetService = snippetService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateSnippetResponse create(@Valid @RequestBody CreateSnippetRequest request) {
        Snippet snippet = snippetService.createSnippet(request);
        return new CreateSnippetResponse(
                snippet.getId(),
                snippet.getShortCode(),
                "/s/" + snippet.getShortCode(),
                snippet.getExpiresAt(),
                snippet.getCreatedAt()
        );
    }

    @GetMapping("/{shortCode}")
    public GetSnippetResponse getByShortCode(@PathVariable String shortCode) {
        Snippet snippet = snippetService.getActiveSnippet(shortCode, true);
        return new GetSnippetResponse(
                snippet.getTitle(),
                snippet.getContent(),
                snippet.getLanguage(),
                snippet.getViewCount(),
                snippet.getCreatedAt(),
                snippet.getExpiresAt(),
                false
        );
    }
}
