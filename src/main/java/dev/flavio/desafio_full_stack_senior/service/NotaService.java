package dev.flavio.desafio_full_stack_senior.service;

import dev.flavio.desafio_full_stack_senior.model.Aluno;
import dev.flavio.desafio_full_stack_senior.model.AlunoTurma;
import dev.flavio.desafio_full_stack_senior.model.Avaliacao;
import dev.flavio.desafio_full_stack_senior.model.Disciplina;
import dev.flavio.desafio_full_stack_senior.model.Nota;
import dev.flavio.desafio_full_stack_senior.presentation.api.dto.NotaLoteDto;
import dev.flavio.desafio_full_stack_senior.repository.AlunoRepository;
import dev.flavio.desafio_full_stack_senior.repository.AlunoTurmaRepository;
import dev.flavio.desafio_full_stack_senior.repository.AvaliacaoRepository;
import dev.flavio.desafio_full_stack_senior.repository.DisciplinaRepository;
import dev.flavio.desafio_full_stack_senior.repository.NotaRepository;
import dev.flavio.desafio_full_stack_senior.service.dto.output.NotaServiceOutput;
import dev.flavio.desafio_full_stack_senior.valueobject.NotasLancadas;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class NotaService {
    private final NotaRepository notaRepository;
    private final AlunoRepository alunoRepository;
    private final AvaliacaoRepository avaliacaoRepository;
    private final AlunoTurmaRepository alunoTurmaRepository;
    private final DisciplinaRepository disciplinaRepository;


    public void salvar(NotaLoteDto notas) {
        var alunoIds = Stream.of(notas.notas()).map(NotaLoteDto.NotaLote::alunoId).toList();
        var avaliacaoIds = Stream.of(notas.notas()).map(NotaLoteDto.NotaLote::avaliacaoId).toList();
        final Map<Long, Aluno> alunos = alunoRepository.findAllById(alunoIds)
                .stream().collect(Collectors.toMap(Aluno::getId, a -> a));
        final Map<Long, Avaliacao> avaliacoes = avaliacaoRepository.findAllById(avaliacaoIds)
                .stream().collect(Collectors.toMap(Avaliacao::getId, a -> a));
        List<Nota> notasCadastradas = notaRepository.findByAlunosAndAvaliacoes(alunoIds, avaliacaoIds);
        final NotasLancadas lancamentos = NotasLancadas.fromList(notasCadastradas);

        final List<Nota> notasParaSalvar = Stream.of(notas.notas()).map(n -> {
            final Nota notaEntity = Optional.ofNullable(lancamentos.buscarNota(n.alunoId(), n.avaliacaoId())).orElseGet(Nota::new);
            notaEntity.setAluno(alunos.get(n.alunoId()));
            notaEntity.setAvaliacao(avaliacoes.get(n.avaliacaoId()));
            notaEntity.setValor(n.nota());
            return notaEntity;
        }).toList();
        var idsNotasAtualizar = Arrays.stream(notas.notas())
                .map( n -> new NotasLancadas.NotaChave(n.alunoId(), n.avaliacaoId()))
                .toList();
        List<Nota> chavesApagar = lancamentos.notasApagar(idsNotasAtualizar);

        notaRepository.saveAll(notasParaSalvar);
        notaRepository.deleteAll(chavesApagar);
    }

    @Transactional(readOnly = true)
    public NotaServiceOutput getNotasLancadas(Long turmaId, Long disciplinaId) {
        final List<AlunoTurma> alunosPorTurma = alunoTurmaRepository.findByTurmaId(turmaId);
        final Disciplina disciplina = disciplinaRepository.findById(disciplinaId).orElseThrow();
        final List<NotaServiceOutput.Avaliacao> avaliacoes = avaliacaoRepository.findByDisciplinaId(disciplinaId)
                .stream()
                .map(
                        a -> new NotaServiceOutput.Avaliacao(a.getId(), a.getDescricao(), a.getPeso())
                ).toList();

        /**
         * Início - Estrutura para evitar problema de N+1
         */
        NotasLancadas notasPorAluno = obterNotasPorAlunoDisciplina(disciplinaId, alunosPorTurma);
        /**
         * Fim - Estrutura para evitar problema de N+1
         */

        List<NotaServiceOutput.Aluno> alunos = alunosPorTurma.stream().map(
                at -> {
                    List<NotaServiceOutput.Nota> notasDto = avaliacoes.stream().map(
                            av -> {
                                NotaServiceOutput.Nota retorno = Optional.ofNullable(notasPorAluno.buscarNota(at.getAluno().getId(), av.id()))
                                        .map(n -> {
                                            return new NotaServiceOutput.Nota(
                                                    n.getValor(),
                                                    n.getAvaliacao().getDescricao(),
                                                    n.getAluno().getId(),
                                                    n.getAvaliacao().getId(),
                                                    n.getAvaliacao().getPeso()

                                            );
                                        })
                                        .orElse(
                                                new NotaServiceOutput.Nota(
                                                        null,
                                                        av.nome(),
                                                        at.getId(),
                                                        av.id(),
                                                        av.peso()

                                                )
                                        );

                                return retorno;
                            }
                    ).toList();

                    return new NotaServiceOutput.Aluno(
                            at.getAluno().getId(),
                            at.getAluno().getNome(),
                            at.getNumeroChamada(),
                            notasDto
                    );
                }
        ).toList();

        return new NotaServiceOutput(
                new NotaServiceOutput.Disciplina(
                        disciplina.getId(),
                        disciplina.getDescricao(),
                        avaliacoes
                ),
                new NotaServiceOutput.Turma(turmaId, alunos)
        );
    }

    private NotasLancadas obterNotasPorAlunoDisciplina(Long disciplinaId, List<AlunoTurma> alunosPorTurma) {
        List<Long> alunoIds = alunosPorTurma.stream().map(AlunoTurma::getAluno).map(a -> a.getId()).toList();
        List<Nota> notasEntity = notaRepository.findByAlunosAndDisciplina(alunoIds, disciplinaId);

        return NotasLancadas.fromAlunosDisciplina(alunoIds, notasEntity);
    }
}
