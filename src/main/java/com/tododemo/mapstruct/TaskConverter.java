package com.tododemo.mapstruct;

import com.tododemo.dto.TaskDTO;
import com.tododemo.entity.Task;
import org.modelmapper.ModelMapper;

import java.util.ArrayList;
import java.util.List;

public class TaskConverter {
    private static final ModelMapper modelMapper = new ModelMapper();

    public static List<TaskDTO> toDtoList(List<Task> entity) {

        List<TaskDTO> taskEntityList = new ArrayList<TaskDTO>();
        for (Task taskEntity : entity) {
            taskEntityList.add(modelMapper.map(taskEntity, TaskDTO.class));
        }

        return taskEntityList;
    }

    public static TaskDTO toDto(Task entity) {
        return modelMapper.map(entity, TaskDTO.class);
    }

    public static Task toEntity(TaskDTO dto) {
        return modelMapper.map(dto, Task.class);
    }
}
