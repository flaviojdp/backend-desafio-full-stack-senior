package dev.flavio.desafio_full_stack_senior.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "disciplina")
public class Disciplina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id") //Deixa explícito o nome da coluna para manter um "padrão"
    Long id;
    @Column(name = "descricao", length = 50) //Deixa explícito o nome da coluna para manter um "padrão"
    String descricao;
}
