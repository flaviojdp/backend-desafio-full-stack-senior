# Desafio Full Stack Senior — Backend

Este repositório contém o backend do desafio técnico para gerir lançamentos de notas por disciplina/turma/aluno.

## Visão rápida
- Aplicação: Spring Boot (Java 17)
- Build: Maven (uso do wrapper `./mvnw`)
- Banco: H2 (in-memory) com `schema.sql` e `data.sql` para seed
- Documentação da API: OpenAPI (SpringDoc)

## Organização do projeto
- `src/main/java/dev/flavio/desafio_full_stack_senior`
  - `model` — entidades JPA (`Aluno`, `AlunoTurma`, `Avaliacao`, `Disciplina`, `Nota`, `Turma`).
  - `repository` — interfaces Spring Data JPA.
  - `service` — regras de negócio (`NotaService`, `DisciplinaService`, `TurmaService`).
  - `presentation/api` — controllers REST (`NotaController`, `DisciplinaResource`, `TurmaResource`).
  - `presentation/web` — controllers para rotas web/templates (`HomeController`).
  - `infrastructure/config` — configurações (OpenAPI, Web config).
  - `exceptions` — tratamento centralizado de erros (`BussinessException`, `ExceptionController`).
  - `valueobject` — objetos de valor para retorno (`NotasLancadas`).
- `src/main/resources` — `application.properties`, `schema.sql`, `data.sql`, `static/` e `templates/`.

## Como executar
Certifique-se de ter Java 17 instalado.

Rodando a aplicação com o wrapper Maven (recomendado):

```bash
# rodar aplicação
./mvnw spring-boot:run

# compilar e rodar testes
./mvnw clean test package
```

A aplicação inicia por padrão em `http://localhost:8080`.

### Documentação da API
Com a aplicação em execução, a UI do OpenAPI/Swagger normalmente fica em:

```
http://localhost:8080/swagger-ui/index.html
```

### Console H2 (opcional)
O H2 console não está habilitado por padrão. Para habilitar, altere `src/main/resources/application.properties` e descomente/adicione:

```properties
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

A conexão padrão é `jdbc:h2:mem:testdb`, usuário `sa` e senha vazia.

## Endpoints principais
- GET /api/disciplinas
  - Lista todas as disciplinas.
- GET /api/turmas
  - Lista todas as turmas.
- POST /api/notas/lote
  - Grava notas em lote (criando/atualizando/excluindo conforme entrada).
  - Payload (JSON):

```json
{
  "turmaId": 1,
  "disciplinaId": 1,
  "notas": [
    { "alunoId": 1, "avaliacaoId": 1, "nota": 8.5 },
    { "alunoId": 2, "avaliacaoId": 2, "nota": 7.0 }
  ]
}
```

- GET /api/notas/lancadas?turmaId={turmaId}&disciplinaId={disciplinaId}
  - Retorna estrutura com disciplina, turmas, alunos e notas já lançadas (inclui avaliações e pesos).


## Dados de seed (presente em `src/main/resources/data.sql`)
O `data.sql` carrega dados de exemplo na inicialização. Resumo:

- Disciplinas:
  - id=1, "Matemática"
  - id=2, "Português"
- Avaliações (ex.: para a disciplina 1 - Matemática):
  - "Prova" peso=5
  - "Trabalho" peso=2
  - "Atividade" peso=1
- Turmas:
  - id=1 "1o. A", id=2 "1o. B", id=3 "1o. C", id=4 "1o. D"
- Alunos (exemplos):
  - id=1 "Aluno 1 turma 1"
  - id=2 "Aluno 2 turma 1"
  - id=3 "Aluno 3 turma 2"
  - id=4 "Aluno 4 turma 2"
- Associação aluno<->turma (`aluno_turma`) com `numero_chamada` preenchido para cada par.

> Observação: o banco é recriado a cada start (veja `application.properties`).

## Decisões técnicas e observações
- Arquitetura em camadas: `presentation` (API/web) → `service` (lógica) → `repository` (persistência) → `model` (entidades). Separação clara facilita testes e manutenção.
- DTOs/Records: usa Java records (`NotaLoteDto`) para inputs, e DTOs em `service.dto.output` para respostas. Validação de entrada é feita com Jakarta Validation (`@NotNull`, `@NotEmpty`, `@Min`, `@Max`).
- Transações: `NotaService` usa operações transacionais apropriadas; leitura com `@Transactional(readOnly=true)` para consultas.
- Evitar N+1: `NotaService` arma estruturas para buscar notas em lote e montar objetos de retorno sem múltiplos selects por aluno (melhoria de performance).
- Tratamento de erros: `ExceptionController` centraliza exceções de negócio (`BussinessException`) e retorna respostas amigáveis.
- Cache: `DisciplinaResource` e `TurmaResource` usam `@Cacheable` para otimizar leitura; se desejar ativar cache efetivamente, configure um `CacheManager` (ex.: `Caffeine`, `ConcurrentMapCacheManager` ou `Redis`).
- Banco: H2 em memória com `spring.jpa.hibernate.ddl-auto=create-drop` para ambiente de desenvolvimento/testes. Para produção, usar um SGBD persistente e profiles para mudar a estratégia.
- OpenAPI/Swagger: `springdoc-openapi` presente para documentação interativa.
- Lombok: usado para redução de boilerplate; certifique-se que sua IDE/compilador está configurado para annotation processing.

## Frontend
- Foi configurado o CORS para http://localhost:4200.
- Para integrar um frontend separado (React/Vue/Angular):
  - Consuma os endpoints REST acima.

## Execução dos testes
Para rodar a suíte de testes:

```bash
./mvnw test
```
