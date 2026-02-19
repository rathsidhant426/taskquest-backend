package com.sidhant.TaskQuest20.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.sidhant.TaskQuest20.enums.Priority;
import com.sidhant.TaskQuest20.enums.ScopeType;
import com.sidhant.TaskQuest20.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@EqualsAndHashCode(onlyExplicitlyIncluded = true, callSuper = false)
@Entity
@Getter
@Setter
public class Task extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String title;
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority defaultPriority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Priority currentPriority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TaskStatus status;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ScopeType scopeType;

    @Column(nullable = false)
    private LocalDate assignedDate;

    private LocalDateTime completedAt;

    @PrePersist
    private void applyDefaults(){
        if(status == null){
            status = TaskStatus.PENDING;
        }


        if(defaultPriority==null){
            defaultPriority = Priority.LOW;
            currentPriority=defaultPriority;
        }
    }


}

