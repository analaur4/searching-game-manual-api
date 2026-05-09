package org.com.searching.game.manual.api.service;

import lombok.RequiredArgsConstructor;
import org.com.searching.game.manual.api.client.OllamaClient;
import org.com.searching.game.manual.api.dto.AiGenerateRequest;
import org.com.searching.game.manual.api.dto.AiGenerateResponse;
import org.com.searching.game.manual.api.dto.OllamaGenerateResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AiGenerateService {

    @Value("${ollama.default-model}")
    private String model;

    private final OllamaClient ollamaClient;

    public AiGenerateResponse askGameManual(AiGenerateRequest request) {
        OllamaGenerateResponse ollamaGenerateResponse = ollamaClient.generate(
                request.prompt(),
                model);

        return new AiGenerateResponse(
                ollamaGenerateResponse.model(),
                ollamaGenerateResponse.response(),
                getDurationMs()
        );
    }

    private Long getDurationMs() {
        long start = System.currentTimeMillis();
        return System.currentTimeMillis() - start;
    }
}
