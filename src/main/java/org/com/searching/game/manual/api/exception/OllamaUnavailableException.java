package org.com.searching.game.manual.api.exception;

public class OllamaUnavailableException extends RuntimeException {
    public OllamaUnavailableException() {
        super("Unavailable service, please try again later.");
    }
}
