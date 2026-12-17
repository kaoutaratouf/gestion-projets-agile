package com.example.GestiondeProjetsAgile.dto.request;

import jakarta.validation.constraints.*;

public record RangRequest(@NotNull @Positive Integer rang) {}
