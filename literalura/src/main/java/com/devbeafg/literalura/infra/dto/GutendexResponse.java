package com.devbeafg.literalura.infra.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record GutendexResponse(
        int count,
        List<LivroAPI> results
) {}