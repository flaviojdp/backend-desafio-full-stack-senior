package dev.flavio.desafio_full_stack_senior.repository;

import dev.flavio.desafio_full_stack_senior.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
}
