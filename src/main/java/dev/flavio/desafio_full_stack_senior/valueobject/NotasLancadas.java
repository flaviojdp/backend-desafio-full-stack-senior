package dev.flavio.desafio_full_stack_senior.valueobject;

import dev.flavio.desafio_full_stack_senior.model.Nota;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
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

    public Nota buscarNota(Long alunoId, Long avaliacaoId) {
        return Optional.ofNullable(notas.get(alunoId))
                .map(mapaAvaliacoes -> mapaAvaliacoes.get(avaliacaoId))
                .orElse(null);
    }

    public List<Nota> notasApagar(List<NotaChave> chavesParaManter) {
        Set<NotaChave> idsManter = new HashSet<>(chavesParaManter);
        return notas.values().stream()
                .flatMap(mapaAvaliacoes -> mapaAvaliacoes.values().stream())
                .filter(nota -> {
                    NotaChave chaveExistente = new NotaChave(nota.getAluno().getId(), nota.getAvaliacao().getId());
                    return !idsManter.contains(chaveExistente);
                })
                .collect(Collectors.toList());

    }

    public record NotaChave(Long alunoId, Long avaliacaoId) {
    }
}
