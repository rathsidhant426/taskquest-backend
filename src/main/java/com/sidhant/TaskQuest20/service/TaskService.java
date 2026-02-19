package com.sidhant.TaskQuest20.service;

import com.sidhant.TaskQuest20.DTOs.TaskRequestDTO;
import com.sidhant.TaskQuest20.DTOs.TaskResponseDTO;
import com.sidhant.TaskQuest20.Exceptions.TaskAlreadyCompletedException;
import com.sidhant.TaskQuest20.Exceptions.TaskNotFoundException;
import com.sidhant.TaskQuest20.Interface.TaskMapper;
import com.sidhant.TaskQuest20.entity.Task;
import com.sidhant.TaskQuest20.enums.ScopeType;
import com.sidhant.TaskQuest20.enums.TaskStatus;
import com.sidhant.TaskQuest20.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepo;
    private final TaskMapper taskMapper;


    public TaskResponseDTO create(TaskRequestDTO taskRequestDTO) {
        Task task = taskMapper.toEntity(taskRequestDTO);
        task.setStatus(TaskStatus.PENDING);
        task.setCurrentPriority(task.getDefaultPriority());
        Task savedTask = taskRepo.save(task);
        return taskMapper.toDto(savedTask);
    }




    public void delete(UUID id)  {
        Task task = taskRepo.findById(id)
                .orElseThrow(() ->
                        new TaskNotFoundException("Task not found"));

        taskRepo.delete(task);


    }


    public List<TaskResponseDTO> fetchTask(ScopeType scopeType, LocalDate assignedDate) {
        List<Task> tasks = taskRepo.findByScopeTypeAndAssignedDate(scopeType,assignedDate);
        return taskMapper.toResponseDtoList(tasks);

    }

    public TaskResponseDTO finishTask(UUID id)  {
        Task existingTask = taskRepo.findById(id)
                .orElseThrow(()->
                    new TaskNotFoundException("Task not found"));


        validateTask(existingTask);
        existingTask.setStatus(TaskStatus.COMPLETED);
        existingTask.setCompletedAt(LocalDateTime.now());
        Task updatedTask = taskRepo.save(existingTask);
        return taskMapper.toDto(updatedTask);


    }

    private void validateTask(Task task)  {
        if(task.getStatus()== TaskStatus.COMPLETED){
            throw new TaskAlreadyCompletedException("Task is already completed");
        }
    }

    public TaskResponseDTO moveTask(UUID id, ScopeType newScopeType, LocalDate newAssignedDate) {
        Task existingTask = taskRepo.findById(id).orElseThrow(() ->
                new TaskNotFoundException("Task not found"));


        validateTask(existingTask);
        existingTask.setScopeType(newScopeType);
        existingTask.setAssignedDate(newAssignedDate);
        Task updatedTask = taskRepo.save(existingTask);
        return taskMapper.toDto(updatedTask);

    }


}



