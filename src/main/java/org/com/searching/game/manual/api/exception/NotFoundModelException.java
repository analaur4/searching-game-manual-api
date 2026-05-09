package org.com.searching.game.manual.api.exception;

public class NotFoundModelException extends RuntimeException {
    public NotFoundModelException() {
        super("Inserted model not found.");
    }
}
