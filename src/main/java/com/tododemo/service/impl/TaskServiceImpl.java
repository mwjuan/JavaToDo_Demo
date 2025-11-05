package com.tododemo.service.impl;

import com.tododemo.dto.TaskDTO;

public interface TaskServiceImpl {
    void deleteTask(Long id);
    TaskDTO getTaskById(Long id);
    TaskDTO createTask(TaskDTO task);

    TaskDTO updateTask(TaskDTO task);
}
