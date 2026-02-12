package dev.flavio.desafio_full_stack_senior.presentation.api;

import dev.flavio.desafio_full_stack_senior.service.BoletimService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/boletim")
@RequiredArgsConstructor
public class BoletimResource {

    private final BoletimService service;

    @GetMapping("/turma/{turmaId}/disciplina/{disciplinaId}/notas-lancadas")
    public ResponseEntity<?> notasLancadas(@PathVariable(value = "turmaId", required = true) Long turmaId,
                                           @PathVariable(value = "disciplinaId", required = true) Long disciplinaId) {
        return ResponseEntity.ok(service.getNotasLancadas(turmaId, disciplinaId));
    }
}
