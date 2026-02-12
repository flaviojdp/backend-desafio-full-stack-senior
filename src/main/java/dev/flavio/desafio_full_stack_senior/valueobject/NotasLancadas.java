package dev.flavio.desafio_full_stack_senior.valueobject;

import dev.flavio.desafio_full_stack_senior.model.Nota;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class NotasLancadas {

    private NotasLancadas(Map<Long, Map<Long, Nota>> notas) {
        this.notas = notas;
    }

    private Map<Long, Map<Long, Nota>> notas;

    public static NotasLancadas fromAlunosDisciplina(List<Long> alunoIds, List<Nota> notasEntity) {
        return new NotasLancadas(
                notasEntity.stream()
                        .collect(
                                Collectors.groupingBy(
                                        n -> n.getAluno().getId(),
                                        Collectors.toMap(
                                                n -> n.getAvaliacao().getId(),
                                                n -> n
                                        )
                                )
                        )
        );
    }

    public Map<Long, Map<Long, Nota>> getNotas() {
        return notas;
    }

    public BigDecimal getNota(Long alunoId, Long avaliacaoId) {
        return Optional.ofNullable(notas.getOrDefault(alunoId, Map.of()).get(avaliacaoId))
                .map(n -> n.getValor())
                .orElse(null);
    }
}
