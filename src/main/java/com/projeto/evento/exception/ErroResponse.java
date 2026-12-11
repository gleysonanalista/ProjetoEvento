package com.projeto.evento.exception;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.Map;

@Schema(description = "Resposta padrão de erro")
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErroResponse(
        @Schema(example = "2026-12-11T09:41:46") LocalDateTime timestamp,
        @Schema(example = "404") int status,
        @Schema(example = "Not Found") String erro,
        @Schema(example = "Evento não encontrado") String mensagem,
        @Schema(description = "Detalhes por campo (apenas em erros de validação)",
                example = "{\"titulo\": \"não deve estar em branco\"}")
        Map<String, String> detalhes
) {
}