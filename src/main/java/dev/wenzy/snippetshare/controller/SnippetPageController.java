package dev.wenzy.snippetshare.controller;

import dev.wenzy.snippetshare.exception.SnippetExpiredException;
import dev.wenzy.snippetshare.model.Snippet;
import dev.wenzy.snippetshare.service.SnippetService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class SnippetPageController {

    private final SnippetService snippetService;

    public SnippetPageController(SnippetService snippetService) {
        this.snippetService = snippetService;
    }

    @GetMapping("/")
    public String index() {
        return "index";
    }

    @GetMapping("/s/{shortCode}")
    public String snippet(@PathVariable String shortCode, Model model) {
        try {
            Snippet snippet = snippetService.getActiveSnippet(shortCode, true);
            model.addAttribute("snippet", snippet);
            model.addAttribute("expired", false);
            return "snippet";
        } catch (SnippetExpiredException e) {
            Snippet snippet = snippetService.getSnippetEvenIfExpired(shortCode);
            model.addAttribute("snippet", snippet);
            model.addAttribute("expired", true);
            return "snippet";
        }
    }
}
