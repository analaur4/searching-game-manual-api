package org.com.searching.game.manual.api.exception.model;

import lombok.Builder;

import java.util.List;

@Builder
public record ApiError(
        String status,
        Integer code,
        List<String> errors
) {
}
