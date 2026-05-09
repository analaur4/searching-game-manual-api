package org.com.searching.game.manual.api.dto;

public record AiGenerateResponse(
        String model,
        String response,
        Long durationMs) {
}
