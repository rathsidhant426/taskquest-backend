package com.sidhant.TaskQuest20.repository;

import com.sidhant.TaskQuest20.entity.Task;
import com.sidhant.TaskQuest20.enums.ScopeType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface TaskRepository extends JpaRepository<Task, UUID> {
    List<Task> findByScopeTypeAndAssignedDate(ScopeType scopeType, LocalDate assignedDate);
}

