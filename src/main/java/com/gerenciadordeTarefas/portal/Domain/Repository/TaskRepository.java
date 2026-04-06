package com.gerenciadordeTarefas.portal.Domain.Repository;

import com.gerenciadordeTarefas.portal.Domain.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Long> {
}
