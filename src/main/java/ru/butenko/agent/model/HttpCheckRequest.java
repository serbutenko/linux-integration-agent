package ru.butenko.agent.model;

import jakarta.validation.constraints.NotBlank;

public record HttpCheckRequest(
        @NotBlank String url
) {
}
