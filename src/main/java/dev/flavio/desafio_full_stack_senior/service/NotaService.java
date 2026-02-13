package dev.flavio.desafio_full_stack_senior.service;

import dev.flavio.desafio_full_stack_senior.model.Aluno;
import dev.flavio.desafio_full_stack_senior.model.Avaliacao;
import dev.flavio.desafio_full_stack_senior.model.Nota;
import dev.flavio.desafio_full_stack_senior.presentation.api.dto.NotaLoteDto;
import dev.flavio.desafio_full_stack_senior.repository.AlunoRepository;
import dev.flavio.desafio_full_stack_senior.repository.AvaliacaoRepository;
import dev.flavio.desafio_full_stack_senior.repository.NotaRepository;
import dev.flavio.desafio_full_stack_senior.valueobject.NotasLancadas;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class NotaService {
    private final NotaRepository notaRepository;
    private final AlunoRepository alunoRepository;
    private final AvaliacaoRepository avaliacaoRepository;

    public void salvar(NotaLoteDto notas) {
        var alunoIds = Stream.of(notas.notas()).map(NotaLoteDto.NotaLote::alunoId).toList();
        var avaliacaoIds = Stream.of(notas.notas()).map(NotaLoteDto.NotaLote::avaliacaoId).toList();
        final Map<Long, Aluno> alunos = alunoRepository.findAllById(alunoIds)
                .stream().collect(Collectors.toMap(Aluno::getId, a -> a));
        final Map<Long, Avaliacao> avaliacoes = avaliacaoRepository.findAllById(avaliacaoIds)
                .stream().collect(Collectors.toMap(Avaliacao::getId, a -> a));
        final NotasLancadas lancamentos = NotasLancadas.fromList(notaRepository.findByAlunosAndAvaliacoes(alunoIds, avaliacaoIds));

        final List<Nota> notasParaSalvar = Stream.of(notas.notas()).map(n -> {
            final Nota notaEntity = lancamentos.buscarNota(n.alunoId(), n.avaliacaoId()).orElseGet(Nota::new);
            notaEntity.setAluno(alunos.get(n.alunoId()));
            notaEntity.setAvaliacao(avaliacoes.get(n.avaliacaoId()));
            notaEntity.setValor(n.nota());
            return notaEntity;
        }).toList();

        notaRepository.saveAll(notasParaSalvar);
    }
}
