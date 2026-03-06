package dev.wenzy.snippetshare.exception;

public class InvalidLanguageException extends RuntimeException {

    public InvalidLanguageException(String language) {
        super("Invalid language: " + language);
    }
}
