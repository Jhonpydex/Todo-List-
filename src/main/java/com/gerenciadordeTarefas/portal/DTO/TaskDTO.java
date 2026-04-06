package com.gerenciadordeTarefas.portal.DTO;

import com.gerenciadordeTarefas.portal.Domain.Enums.Difficulty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;
public record TaskDTO(@NotBlank  String titulo,@NotBlank String descricao,@NotNull Difficulty dificuldade, Date dataVencimento) {
}
