package dev.flavio.desafio_full_stack_senior.presentation.api;

import dev.flavio.desafio_full_stack_senior.model.Turma;
import dev.flavio.desafio_full_stack_senior.service.TurmaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/turmas")
@RequiredArgsConstructor
@Tag(name = "Turma", description = "Consulta de turmas")
public class TurmaResource {
    private final TurmaService service;

    @GetMapping
    @Cacheable
    public ResponseEntity<List<Turma>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }
}
