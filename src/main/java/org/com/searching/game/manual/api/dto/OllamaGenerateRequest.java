package org.com.searching.game.manual.api.dto;

import java.util.Map;

public record OllamaGenerateRequest(
        String model,
        String prompt,
        Boolean stream,
        Map<String, Object> options
) { }
