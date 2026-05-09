package org.com.searching.game.manual.api.exception;

public class UnexpectErrorException extends RuntimeException {
    public UnexpectErrorException() {
        super("Unexpected error ocurred.");
    }
}
