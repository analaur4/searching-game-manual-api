package org.com.searching.game.manual.api.exception.model;

public record FieldErrorResponse(
        String field,
        Object rejectedValue,
        String message
) {
}
