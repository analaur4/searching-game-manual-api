package org.com.searching.game.manual.api.service;

import lombok.RequiredArgsConstructor;
import org.com.searching.game.manual.api.client.OllamaClient;
import org.com.searching.game.manual.api.dto.AiGenerateRequest;
import org.com.searching.game.manual.api.dto.AiGenerateResponse;
import org.com.searching.game.manual.api.dto.OllamaGenerateResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiGenerateService {

    @Value("${ollama.default-model}")
    private String model;

    private final OllamaClient ollamaClient;

    public AiGenerateResponse askGameManual(AiGenerateRequest request) {
        long start = System.currentTimeMillis();
        OllamaGenerateResponse ollamaGenerateResponse = ollamaClient.generate(
                model,
                request.prompt(),
                Map.of("temperature", request.temperature())
        );

        long durationMs = System.currentTimeMillis() - start;

        return new AiGenerateResponse(
                ollamaGenerateResponse.model(),
                ollamaGenerateResponse.response(),
                durationMs
        );
    }

}
