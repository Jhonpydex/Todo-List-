package com.gerenciadordeTarefas.portal.Controller;

import com.gerenciadordeTarefas.portal.DTO.TaskDTO;
import com.gerenciadordeTarefas.portal.DTO.UpdateStatusDTO;
import com.gerenciadordeTarefas.portal.DTO.UpdateTaskDTO;
import com.gerenciadordeTarefas.portal.Domain.Repository.TaskRepository;
import com.gerenciadordeTarefas.portal.Domain.Task;
import com.gerenciadordeTarefas.portal.Service.TaskService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/task")
@AllArgsConstructor
public class TaskController {

    private final TaskService service;

    @Autowired
    TaskRepository repository;

    @GetMapping("/search")
    public List<Task> getAllTask(){
        return service.getAllTask();
    }

    @GetMapping("/search/{id}")
    public ResponseEntity<Task> getById(@PathVariable Long id){
        Task task = service.getById(id);
        return ResponseEntity.ok(task);
    }

    @PutMapping("/refresh/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id,
                                           @RequestBody @Valid UpdateTaskDTO updateTaskDTO){
        Task updateTask = service.update(id,updateTaskDTO);
        return ResponseEntity.ok(updateTask);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Object> deleteId(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/create")
    public ResponseEntity<Task> create(@RequestBody @Valid TaskDTO taskDTO){
    Task task = service.create(taskDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(task);
    }
}


