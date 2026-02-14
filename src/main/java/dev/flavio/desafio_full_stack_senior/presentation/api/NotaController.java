package dev.flavio.desafio_full_stack_senior.presentation.api;

import dev.flavio.desafio_full_stack_senior.presentation.api.dto.NotaLoteDto;
import dev.flavio.desafio_full_stack_senior.service.NotaService;
import dev.flavio.desafio_full_stack_senior.service.dto.output.NotaServiceOutput;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notas")
@RequiredArgsConstructor
@Tag(name = "Notas", description = "Consulta e lançamento de notas dos alunos")
public class NotaController {
    private final NotaService notaService;

    @PostMapping("/lote")
    public ResponseEntity<?> gravarLotes(@RequestBody @Valid NotaLoteDto notas){
        notaService.salvar(notas);
        return ResponseEntity.ok(notas);
    }

    @GetMapping("/lancadas")
    public ResponseEntity<NotaServiceOutput> notasLancadas(@RequestParam(value = "turmaId", required = true) Long turmaId,
                                                           @RequestParam(value = "disciplinaId", required = true) Long disciplinaId){
        return ResponseEntity.ok(notaService.getNotasLancadas(turmaId, disciplinaId));
    }
}
