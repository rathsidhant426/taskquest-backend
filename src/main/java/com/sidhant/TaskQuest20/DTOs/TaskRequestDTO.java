package com.sidhant.TaskQuest20.DTOs;

import com.sidhant.TaskQuest20.enums.Priority;
import com.sidhant.TaskQuest20.enums.ScopeType;
import com.sidhant.TaskQuest20.enums.TaskStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskRequestDTO {

    @NotBlank(message = "Title cannot be empty")
    private String title;

    private String description;

    @NotNull(message = "scope cannot be null")
    private ScopeType scopeType;

    @NotNull(message = "Assigned date cannot be null")
    private LocalDate assignedDate;

    @NotNull(message = "Default Priority cannot be null")
    private Priority defaultPriority;

}
