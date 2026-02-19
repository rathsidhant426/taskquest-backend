package com.sidhant.TaskQuest20.controller;

import com.sidhant.TaskQuest20.DTOs.TaskRequestDTO;
import com.sidhant.TaskQuest20.DTOs.TaskResponseDTO;
import com.sidhant.TaskQuest20.Exceptions.TaskNotFoundException;
import com.sidhant.TaskQuest20.enums.ScopeType;
import com.sidhant.TaskQuest20.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/task-quest")
@RequiredArgsConstructor
public class TaskController {
    private final TaskService service;


    @PostMapping("/tasks")
    public ResponseEntity<?> create(@Valid @RequestBody TaskRequestDTO taskRequestDTO) {
        TaskResponseDTO taskResponseDTO = service.create(taskRequestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(taskResponseDTO);
    }

    @GetMapping("/tasks")
    public ResponseEntity<?> fetchTask(@RequestParam ScopeType scopeType,
                                       @RequestParam LocalDate assignedDate){
        List<TaskResponseDTO> taskResponseDTOS = service.fetchTask(scopeType,assignedDate);

        return ResponseEntity.status(HttpStatus.OK).body(taskResponseDTOS);
    }

    @PatchMapping("/tasks/{id}/complete")
    public ResponseEntity<?> finishTask(@PathVariable UUID id) throws IOException {
        TaskResponseDTO taskResponseDTO = service.finishTask(id);
        if(taskResponseDTO!=null){
            return ResponseEntity.status(HttpStatus.OK).body(taskResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Task is not present");
    }



    @PatchMapping("/tasks/{id}/move")
    public ResponseEntity<?> moveTask(@PathVariable UUID id ,@RequestParam ScopeType newScopeType,
    @RequestParam LocalDate newAssignedDate) throws IOException {
        TaskResponseDTO taskResponseDTO = service.moveTask(id, newScopeType, newAssignedDate);
        if(taskResponseDTO!=null){
            return ResponseEntity.status(HttpStatus.OK).body(taskResponseDTO);
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Task cannot be moved");

    }


    @DeleteMapping("/tasks/{id}")
    public ResponseEntity<?> delete(@PathVariable UUID id)  {

        service.delete(id);
        return  ResponseEntity.status(HttpStatus.OK).body("Task Deleted Successfully");
    }
}
