package dev.flavio.desafio_full_stack_senior.service;

import dev.flavio.desafio_full_stack_senior.service.dto.output.NotaServiceOutput;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class NotaServiceTest {

    private static class Default {
        public static final long TURMA_ID = 1L;
        public static final long DISCIPLINA_ID = 1L;
    }

    @Autowired
    private NotaService service;

    @Test
    public void testNotasLancadas() {
        assertNotNull(service);
        NotaServiceOutput notasLancadas = service.getNotasLancadas(Default.TURMA_ID, Default.DISCIPLINA_ID);
        assertEquals(2, notasLancadas.turma().alunos().size(), "Deve ter apenas 2 alunos");
        assertEquals("Matemática", notasLancadas.disciplina().nome(), "Nome incorreto");
        assertEquals(1, notasLancadas.turma().alunos().get(0).numeroChamada(), "Número da chamada incorreto");
        assertEquals(3, notasLancadas.disciplina().avaliacoes().size(), "Não foi encontrado as 3 avaliações");
        assertEquals(notasLancadas.disciplina().avaliacoes().size(), notasLancadas.turma().alunos().get(0).notas().size(), "Notas diferentes de avaliações");
    }

}