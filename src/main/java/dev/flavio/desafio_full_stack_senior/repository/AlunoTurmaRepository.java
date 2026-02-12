package dev.flavio.desafio_full_stack_senior.repository;

import dev.flavio.desafio_full_stack_senior.model.AlunoTurma;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlunoTurmaRepository extends JpaRepository<AlunoTurma, Long> {
    List<AlunoTurma> findByTurmaId(Long turmaId);
}
