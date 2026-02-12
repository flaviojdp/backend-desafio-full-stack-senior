CREATE TABLE IF NOT EXISTS disciplina(
    id INT AUTO_INCREMENT PRIMARY KEY,
    descricao varchar(50)
);

CREATE TABLE IF NOT EXISTS avaliacao(
    id INT AUTO_INCREMENT PRIMARY KEY,
    descricao varchar(50),
    peso int,
    disciplina_id int,
    FOREIGN KEY (disciplina_id) REFERENCES disciplina(id)
);

CREATE TABLE IF NOT EXISTS turma(
    id INT AUTO_INCREMENT PRIMARY KEY,
    descricao varchar(50)
);


CREATE TABLE IF NOT EXISTS aluno(
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome varchar(100)
);

CREATE TABLE IF NOT EXISTS aluno_turma(
    id INT AUTO_INCREMENT PRIMARY KEY,
    aluno_id int,
    turma_id int,
    numero_chamada int,
    FOREIGN KEY (aluno_id) REFERENCES aluno(id),
    FOREIGN KEY (turma_id) REFERENCES turma(id),
    unique(aluno_id, turma_id, numero_chamada)
);
