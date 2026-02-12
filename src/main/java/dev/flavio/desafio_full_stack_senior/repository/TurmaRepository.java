package dev.flavio.desafio_full_stack_senior.repository;

import dev.flavio.desafio_full_stack_senior.model.Turma;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TurmaRepository extends JpaRepository<Turma, Long> {
}
