package dev.wenzy.snippetshare.exception;

public class SnippetNotFoundException extends RuntimeException {

    public SnippetNotFoundException(String shortCode) {
        super("Snippet does not exist: " + shortCode);
    }
}
