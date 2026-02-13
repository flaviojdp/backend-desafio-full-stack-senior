package dev.flavio.desafio_full_stack_senior.repository;

import dev.flavio.desafio_full_stack_senior.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface NotaRepository extends JpaRepository<Nota, Long> {
    Optional<Nota> findByAlunoIdAndAvaliacaoId(Long alunoId, Long avaliacaoId);

    @Query("""
                SELECT n
                FROM Nota n
                WHERE n.aluno.id IN :alunoIds
                  AND n.avaliacao.disciplina.id = :disciplinaId
            """)
    List<Nota> findByAlunosAndDisciplina(List<Long> alunoIds, Long disciplinaId);

    @Query("""
                SELECT n
                FROM Nota n
                WHERE n.aluno.id IN :alunoIds
                  AND n.avaliacao.id IN :avaliacaoIds
            """)
    List<Nota> findByAlunosAndAvaliacoes(List<Long> alunoIds, List<Long> avaliacaoIds);
}
