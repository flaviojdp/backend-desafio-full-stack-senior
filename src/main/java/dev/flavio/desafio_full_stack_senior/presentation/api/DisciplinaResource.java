package dev.flavio.desafio_full_stack_senior.presentation.api;

import dev.flavio.desafio_full_stack_senior.model.Disciplina;
import dev.flavio.desafio_full_stack_senior.service.DisciplinaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/disciplinas")
@RequiredArgsConstructor
@Tag(name = "Disciplinas", description = "Consulta de disciplinas")
public class DisciplinaResource {
    private final DisciplinaService service;

    @GetMapping
    @Cacheable
    public ResponseEntity<List<Disciplina>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }
}
