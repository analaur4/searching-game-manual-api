package org.com.searching.game.manual.api.exception;

public class OllamaBadRequestException extends RuntimeException {
    public OllamaBadRequestException() {
        super("Bad request, please check your input and try again.");
    }
}
