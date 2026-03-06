package dev.wenzy.snippetshare.exception;

public class InvalidExpireOptionException extends RuntimeException {

    public InvalidExpireOptionException(String value) {
        super("Invalid expire option: " + value);
    }
}
