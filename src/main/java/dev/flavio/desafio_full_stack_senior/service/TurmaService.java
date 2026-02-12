package dev.flavio.desafio_full_stack_senior.service;

import dev.flavio.desafio_full_stack_senior.model.Turma;
import dev.flavio.desafio_full_stack_senior.repository.TurmaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TurmaService {
    private final TurmaRepository repository;

    public List<Turma> listAll() {
        return repository.findAll();
    }
}
