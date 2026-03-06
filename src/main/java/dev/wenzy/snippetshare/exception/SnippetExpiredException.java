package dev.wenzy.snippetshare.exception;

public class SnippetExpiredException extends RuntimeException {

    public SnippetExpiredException(String shortCode) {
        super("Snippet has expired: " + shortCode);
    }
}
