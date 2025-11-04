package com.scalian.main.domain.request;

import jakarta.validation.constraints.NotBlank;

public record UserRequest(
        @NotBlank String name
) {}

