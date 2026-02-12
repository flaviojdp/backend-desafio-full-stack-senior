package dev.flavio.desafio_full_stack_senior.repository;

import dev.flavio.desafio_full_stack_senior.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface NotaRepository extends JpaRepository<Nota, Long> {
    List<Nota> findByAlunoIdAndAvaliacaoId(Long alunoId, Long avaliacaoId);

    @Query("""
                SELECT n
                FROM Nota n
                WHERE n.aluno.id IN :alunoIds
                  AND n.avaliacao.disciplina.id = :disciplinaId
            """)
    List<Nota> findByAlunosAndDisciplina(
            List<Long> alunoIds,
            Long disciplinaId
    );

}
