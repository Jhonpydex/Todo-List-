package com.gerenciadordeTarefas.portal.DTO;

import com.gerenciadordeTarefas.portal.Domain.Enums.Difficulty;
import com.gerenciadordeTarefas.portal.Domain.Enums.Status;

import java.util.Date;

public record UpdateTaskDTO
        (String titulo,
         String descricao,
         Difficulty dificuldade,
         Status status,
         Date dataVencimento) {
}
