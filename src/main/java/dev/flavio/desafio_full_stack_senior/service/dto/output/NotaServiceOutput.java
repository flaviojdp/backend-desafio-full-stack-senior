package dev.flavio.desafio_full_stack_senior.service.dto.output;

import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.util.List;

@Schema(description = "Estrutura de retorno da busca por notas lançadas")
public record NotaServiceOutput(
        Disciplina disciplina,
        Turma turma
) {

    @Schema(name = "DisciplinaOutput")
    public record Disciplina(Long id, String nome, List<Avaliacao> avaliacoes) {
    }

    @Schema(name = "AvaliacaoOutput")
    public record Avaliacao(Long id, String nome, Integer peso) {
    }

    @Schema(name = "AlunoOutput")
    public record Aluno(Long id, String nome, Integer numeroChamada, List<Nota> notas) {
    }

    @Schema(name = "NotaOutput")
    public record Nota(BigDecimal nota, String descricao, Long alunoId, Long avaliacaoId, Integer peso) {
    }

    @Schema(name = "TurmaOutput")
    public record Turma(Long id,
                        @ArraySchema(schema = @Schema(implementation = Aluno.class))
                        List<Aluno> alunos){}
}
