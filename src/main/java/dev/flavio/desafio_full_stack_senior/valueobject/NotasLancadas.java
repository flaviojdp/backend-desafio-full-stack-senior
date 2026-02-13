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

    public static NotasLancadas fromList(List<Nota> notasEntity) {
        Map<Long, Map<Long, Nota>> mapa = notasEntity.stream()
                .collect(Collectors.groupingBy(
                        n -> n.getAluno().getId(),
                        Collectors.toMap(
                                n -> n.getAvaliacao().getId(),
                                n -> n,
                                (existente, novo) -> existente // Merge function para evitar duplicatas acidentais
                        )
                ));
        return new NotasLancadas(mapa);
    }

    public Optional<Nota> buscarNota(Long alunoId, Long avaliacaoId) {
        return Optional.ofNullable(notas.get(alunoId))
                .map(mapaAvaliacoes -> mapaAvaliacoes.get(avaliacaoId));
    }
}
