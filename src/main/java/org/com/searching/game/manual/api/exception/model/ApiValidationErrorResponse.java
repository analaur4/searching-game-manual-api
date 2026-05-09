package org.com.searching.game.manual.api.exception.model;

import java.util.List;

public record ApiValidationErrorResponse(
        int status,
        String error,
        String message,
        List<FieldErrorResponse> fields
) {
}
