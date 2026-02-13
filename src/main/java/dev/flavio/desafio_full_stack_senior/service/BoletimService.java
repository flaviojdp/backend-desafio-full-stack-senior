package dev.flavio.desafio_full_stack_senior.service;

import dev.flavio.desafio_full_stack_senior.model.AlunoTurma;
import dev.flavio.desafio_full_stack_senior.model.Disciplina;
import dev.flavio.desafio_full_stack_senior.model.Nota;
import dev.flavio.desafio_full_stack_senior.repository.AlunoTurmaRepository;
import dev.flavio.desafio_full_stack_senior.repository.AvaliacaoRepository;
import dev.flavio.desafio_full_stack_senior.repository.DisciplinaRepository;
import dev.flavio.desafio_full_stack_senior.repository.NotaRepository;
import dev.flavio.desafio_full_stack_senior.service.dto.output.BoletimOutput;
import dev.flavio.desafio_full_stack_senior.valueobject.NotasLancadas;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BoletimService {
    private final AlunoTurmaRepository alunoTurmaRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final AvaliacaoRepository avaliacaoRepository;
    private final NotaRepository notaRepository;


    @Transactional(readOnly = true)
    public BoletimOutput getNotasLancadas(Long turmaId, Long disciplinaId) {
        final List<AlunoTurma> alunosPorTurma = alunoTurmaRepository.findByTurmaId(turmaId);
        final Disciplina disciplina = disciplinaRepository.findById(disciplinaId).orElseThrow();
        final List<BoletimOutput.Avaliacao> avaliacoes = avaliacaoRepository.findByDisciplinaId(disciplinaId)
                .stream()
                .map(
                        a -> new BoletimOutput.Avaliacao(a.getId(), a.getDescricao(), a.getPeso())
                ).toList();

        /**
         * Início - Estrutura para evitar problema de N+1
         */
        NotasLancadas notasPorAluno = obterNotasPorAlunoDisciplina(disciplinaId, alunosPorTurma);
        /**
         * Fim - Estrutura para evitar problema de N+1
         */

        List<BoletimOutput.Aluno> alunos = alunosPorTurma.stream().map(
                at -> {
                    List<BoletimOutput.Nota> notasDto = avaliacoes.stream().map(
                            av -> {
                                return new BoletimOutput.Nota(
                                        notasPorAluno.buscarNota(at.getAluno().getId(), av.id())
                                                .map(Nota::getValor)
                                                .orElse(null),
                                        av.nome()
                                );
                            }
                    ).toList();

                    return new BoletimOutput.Aluno(
                            at.getAluno().getId(),
                            at.getAluno().getNome(),
                            at.getNumeroChamada(),
                            notasDto
                    );
                }
        ).toList();

        return new BoletimOutput(
                new BoletimOutput.Disciplina(
                        disciplina.getDescricao(),
                        avaliacoes
                ),
                alunos
        );
    }

    private NotasLancadas obterNotasPorAlunoDisciplina(Long disciplinaId, List<AlunoTurma> alunosPorTurma) {
        List<Long> alunoIds = alunosPorTurma.stream().map(AlunoTurma::getAluno).map(a -> a.getId()).toList();
        List<Nota> notasEntity = notaRepository.findByAlunosAndDisciplina(alunoIds, disciplinaId);

        return NotasLancadas.fromAlunosDisciplina(alunoIds, notasEntity);
    }
}
