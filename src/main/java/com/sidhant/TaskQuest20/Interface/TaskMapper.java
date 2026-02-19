package com.sidhant.TaskQuest20.Interface;

import com.sidhant.TaskQuest20.DTOs.TaskRequestDTO;
import com.sidhant.TaskQuest20.DTOs.TaskResponseDTO;
import com.sidhant.TaskQuest20.entity.Task;
import org.mapstruct.Mapper;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;

@Mapper(componentModel = "spring",nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface TaskMapper {
    Task toEntity(TaskRequestDTO taskRequestDTO);

    TaskResponseDTO toDto(Task task);

    List<TaskResponseDTO> toResponseDtoList(List<Task> tasks);


}
