package org.com.searching.game.manual.api.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.com.searching.game.manual.api.dto.OllamaGenerateRequest;
import org.com.searching.game.manual.api.dto.OllamaGenerateResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;

@Slf4j
@Component
@RequiredArgsConstructor
public class OllamaClient {

    @Value("${ollama.timeout-seconds}")
    private Integer timeoutSeconds;

    private final WebClient ollamaWebClient;

    public OllamaGenerateResponse generate(
            String model,
            String prompt
    ) {

        OllamaGenerateRequest request =
                new OllamaGenerateRequest(
                        model,
                        prompt,
                        false
                );

        log.info("Model enviado para Ollama: [{}]", request.model());
        log.info("Prompt enviado para Ollama: [{}]", request.prompt());

        return ollamaWebClient
                .post()
                .uri("/api/generate")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .retrieve()
                .onStatus(
                        HttpStatusCode::isError,
                        response -> response.bodyToMono(String.class)
                                .map(RuntimeException::new)
                )
                .bodyToMono(OllamaGenerateResponse.class)
                .timeout(Duration.ofSeconds(timeoutSeconds))
                .block();
    }
}
