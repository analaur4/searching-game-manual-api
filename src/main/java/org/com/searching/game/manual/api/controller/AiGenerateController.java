package org.com.searching.game.manual.api.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.com.searching.game.manual.api.dto.AiGenerateRequest;
import org.com.searching.game.manual.api.dto.AiGenerateResponse;
import org.com.searching.game.manual.api.service.AiGenerateService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AiGenerateController {

    private final AiGenerateService aiService;

    @PostMapping("/generate")
    public AiGenerateResponse generate(@RequestBody @Valid AiGenerateRequest request) {
        return aiService.askGameManual(request);
    }
}
