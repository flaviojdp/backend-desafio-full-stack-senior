package dev.flavio.desafio_full_stack_senior.service.dto.output;

import java.math.BigDecimal;
import java.util.List;

public record BoletimOutput(
        Disciplina disciplina,
        List<Aluno> alunos
) {

    public record Disciplina(String nome, List<Avaliacao> avaliacoes) {
    }

    public record Avaliacao(Long id, String nome, Integer peso) {
    }

    public record Aluno(Long id, String nome, Integer numeroChamada, List<Nota> notas) {
    }

    public record Nota(BigDecimal nota, String descricao) {
        public String getNota() {
            return nota == null ? "-" : nota.toString();
        }
    }

}
