package dev.flavio.desafio_full_stack_senior.presentation.api;

import dev.flavio.desafio_full_stack_senior.presentation.api.dto.NotaLoteDto;
import dev.flavio.desafio_full_stack_senior.service.NotaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notas")
@RequiredArgsConstructor
public class NotaController {
    private final NotaService notaService;

    @PostMapping("/lote")
    public ResponseEntity<?> gravarLotes(@RequestBody @Valid NotaLoteDto notas){
        notaService.salvar(notas);
        return ResponseEntity.ok(notas);
    }
}
