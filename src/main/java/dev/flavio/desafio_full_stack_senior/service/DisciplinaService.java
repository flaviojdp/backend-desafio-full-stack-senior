package dev.flavio.desafio_full_stack_senior.service;

import dev.flavio.desafio_full_stack_senior.model.Disciplina;
import dev.flavio.desafio_full_stack_senior.repository.DisciplinaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DisciplinaService {
    private final DisciplinaRepository repository;

    public List<Disciplina> listAll() {
        return repository.findAll();
    }
}
