package com.gerenciadordeTarefas.portal.Domain;

import com.gerenciadordeTarefas.portal.Domain.Enums.Difficulty;
import com.gerenciadordeTarefas.portal.Domain.Enums.Status;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@Entity
@Table(name = "tb_Task")
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//Cria id automatico conforme for sendo criados
    private Long id;

    private String titulo;
    private String descricao;
    private Difficulty dificuldade;
    private Status status;
    private LocalDateTime dataCriacao;
    private Date dataVencimento;
    private LocalDateTime dataconclusao;


}
