package com.sidhant.TaskQuest20.DTOs;

import com.sidhant.TaskQuest20.enums.Priority;
import com.sidhant.TaskQuest20.enums.ScopeType;
import com.sidhant.TaskQuest20.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TaskResponseDTO {

    private UUID id;
    private String title;
    private String description;
    private ScopeType scopeType;
    private LocalDate assignedDate;
    private Priority defaultPriority;
    private Priority currentPriority;
    private TaskStatus status;
}
