--Disciplinas
insert into disciplina (id, descricao) values (1, 'Matemática');
insert into disciplina (id, descricao) values (2, 'Português');

--Avaliacao
insert into avaliacao(descricao, peso, disciplina_id) values ('Prova', 5, 1);
insert into avaliacao(descricao, peso, disciplina_id) values ('Trabalho', 2, 1);
insert into avaliacao(descricao, peso, disciplina_id) values ('Atividade', 1, 1);

--Turmas
insert into turma(id, descricao) values (1, '1o. A');
insert into turma(id, descricao) values (2, '1o. B');
insert into turma(id, descricao) values (3, '1o. C');
insert into turma(id, descricao) values (4, '1o. D');

--Alunos
insert into aluno(id, nome) values (1, 'Aluno 1 turma 1');
insert into aluno(id, nome) values (2, 'Aluno 2 turma 1');
insert into aluno(id, nome) values (3, 'Aluno 3 turma 2');
insert into aluno(id, nome) values (4, 'Aluno 4 turma 2');

--Alunos Turma
insert into aluno_turma(id, aluno_id, turma_id, numero_chamada) values (1, 1, 1, 1);
insert into aluno_turma(id, aluno_id, turma_id, numero_chamada) values (2, 2, 1, 2);
insert into aluno_turma(id, aluno_id, turma_id, numero_chamada) values (3, 3, 2, 1);
insert into aluno_turma(id, aluno_id, turma_id, numero_chamada) values (4, 4, 2, 2);
