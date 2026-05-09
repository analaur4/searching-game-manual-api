package org.com.searching.game.manual.api.client;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.com.searching.game.manual.api.dto.OllamaGenerateRequest;
import org.com.searching.game.manual.api.dto.OllamaGenerateResponse;
import org.com.searching.game.manual.api.exception.OllamaBadRequestException;
import org.com.searching.game.manual.api.exception.OllamaUnavailableException;
import org.com.searching.game.manual.api.exception.TimeoutException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.Map;

@Slf4j
@Component
@RequiredArgsConstructor
public class OllamaClient {

    @Value("${ollama.timeout-seconds}")
    private Integer timeoutSeconds;

    private final WebClient ollamaWebClient;

    public OllamaGenerateResponse generate(String model, String prompt, Map<String, Object> temperature) throws RuntimeException {
        OllamaGenerateRequest request = new OllamaGenerateRequest(model, prompt, false, temperature);

        log.info("Model enviado para Ollama: [{}]", request.model());
        log.info("Prompt enviado para Ollama: [{}]", request.prompt());

        try {
            return ollamaWebClient
                    .post()
                    .uri("/api/generate")
                    .contentType(MediaType.APPLICATION_JSON)
                    .bodyValue(request)
                    .retrieve()
                    .onStatus(
                            HttpStatusCode::is4xxClientError,
                            response -> response.bodyToMono(String.class)
                                    .map(body -> new OllamaBadRequestException())
                    )
                    .onStatus(
                            HttpStatusCode::is5xxServerError,
                            response -> response.bodyToMono(String.class)
                                    .map(body -> new OllamaUnavailableException())
                    )
                    .bodyToMono(OllamaGenerateResponse.class)
                    .timeout(Duration.ofSeconds(timeoutSeconds))
                    .onErrorMap(
                            java.util.concurrent.TimeoutException.class,
                            exception -> new TimeoutException()
                            )
                    .block();
        } catch (TimeoutException e) {
            log.error("Ollama request timed out: {}", e.getMessage());
            throw new TimeoutException();
        } catch (OllamaBadRequestException | OllamaUnavailableException e) {
            log.error("Ollama request error: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Unexpected error during Ollama request: {}", e.getMessage());
            throw new RuntimeException("Unexpected error during Ollama request");
        }
    }
}
