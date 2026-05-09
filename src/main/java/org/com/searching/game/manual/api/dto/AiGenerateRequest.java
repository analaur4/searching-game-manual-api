package org.com.searching.game.manual.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Range;

public record AiGenerateRequest(
        @NotBlank
        @NotNull
        String prompt,
        @Range(min = 0, max = 2)
        Double temperature) {
}
