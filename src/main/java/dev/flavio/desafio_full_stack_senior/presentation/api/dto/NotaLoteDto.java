package dev.flavio.desafio_full_stack_senior.presentation.api.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record NotaLoteDto(
        @NotNull
        Long turmaId,
        @NotNull
        Long disciplinaId,
        @NotEmpty
        @Valid
        NotaLote[] notas) {
    public record NotaLote(
            @NotNull
            Long alunoId,
            @NotNull
            Long avaliacaoId, BigDecimal nota) {
    }
}
