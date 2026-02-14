package dev.flavio.desafio_full_stack_senior.presentation.api.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

@Schema(description = "Informações necessárias para gravar a nota em lote")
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
            Long avaliacaoId,
            @Max(10)
            @Min(0)
            BigDecimal nota) {
    }
}
