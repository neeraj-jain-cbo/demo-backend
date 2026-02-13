package com.example.demo.mapper;

import com.example.demo.dto.TaskDto;
import com.example.demo.domain.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    Task toEntity(TaskDto dto);
    TaskDto toDto(Task task);
}
