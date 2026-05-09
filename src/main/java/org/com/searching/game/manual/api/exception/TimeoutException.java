package org.com.searching.game.manual.api.exception;

public class TimeoutException extends RuntimeException {
    public TimeoutException() {
        super("Response time exceeded the limit.");
    }
}
