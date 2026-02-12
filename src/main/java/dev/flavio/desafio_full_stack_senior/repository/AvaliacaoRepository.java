package dev.flavio.desafio_full_stack_senior.repository;


import dev.flavio.desafio_full_stack_senior.model.Avaliacao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvaliacaoRepository extends JpaRepository<Avaliacao, Long> {
    List<Avaliacao> findByDisciplinaId(Long disciplinaId);
}
