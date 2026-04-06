package com.gerenciadordeTarefas.portal.Service;

import com.gerenciadordeTarefas.portal.DTO.TaskDTO;
import com.gerenciadordeTarefas.portal.DTO.UpdateStatusDTO;
import com.gerenciadordeTarefas.portal.DTO.UpdateTaskDTO;
import com.gerenciadordeTarefas.portal.Domain.Enums.Status;
import com.gerenciadordeTarefas.portal.Domain.Repository.TaskRepository;
import com.gerenciadordeTarefas.portal.Domain.Task;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class TaskService {

    private final TaskRepository repository;

    public List<Task> getAllTask(){
        return repository.findAll();
    }

    public Task getById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Task com id "+id+" não encontrada!"));
    }

    public Task create(TaskDTO dto){
        Task task = new Task();

        task.setTitulo(dto.titulo());
        task.setDescricao(dto.descricao());
        task.setDificuldade(dto.dificuldade());

        task.setStatus(Status.PENDING);
        task.setDataCriacao(LocalDateTime.now());
        task.setDataconclusao(null);

        task.setDataVencimento(dto.dataVencimento());
        return repository.save(task);
    }

    @Transactional
    public Task update(Long id, UpdateTaskDTO updateTaskDTO){
        Task task = repository.findById(id)
                .orElseThrow(()-> new RuntimeException("Task não encontrada!"));

        Status statusAntigo = task.getStatus();

        Status statusNovo = updateTaskDTO.status();
        task.setTitulo(updateTaskDTO.titulo());
        task.setDescricao(updateTaskDTO.descricao());
        task.setDificuldade(updateTaskDTO.dificuldade());
        task.setDataVencimento(updateTaskDTO.dataVencimento());
        task.setStatus(updateTaskDTO.status());
        if ((statusNovo == Status.DONE || statusNovo == Status.CANCELED)
                && task.getDataconclusao() == null) {
            task.setDataconclusao(LocalDateTime.now());
        }
        return repository.save(task);
    }

    public Task delete(Long id){
        Task existe = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task não encontrada!"));
       repository.delete(existe);
       return existe;
    }
}
