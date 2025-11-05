package com.tododemo.service;

import com.tododemo.common.BizException;
import com.tododemo.common.CurrentLocal;
import com.tododemo.dto.TaskDTO;
import com.tododemo.entity.Task;
import com.tododemo.enu.TaskStatus;
import com.tododemo.exception.TaskErrorException;
import com.tododemo.mapstruct.TaskConverter;
import com.tododemo.repository.TaskRepository;
import com.tododemo.service.impl.TaskServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.lang.reflect.Field;
import java.util.Date;

@Service
public class TaskService implements TaskServiceImpl {
    @Autowired
    TaskRepository taskRepository;
    @Autowired
    LogService logService;

    @Override
    public void deleteTask(Long id) {
        if (null == id) {
            throw new BizException(TaskErrorException.TASK_DELETE_ERROR);
        }
        logService.info(String.format("TaskService receive deleteTask id: %s", id));
        try {
            taskRepository.deleteById(id);
        } catch (Exception error) {
            throw new BizException(TaskErrorException.TASK_DELETE_ERROR);
        }
        logService.info(String.format("TaskService deleteTask id = %s success", id));
    }

    public Page<TaskDTO> getAllTasks(TaskDTO taskDTO) {
        Pageable pageable = PageRequest.of(taskDTO.getPageNum() - 1, taskDTO.getPageSize());
        Page<Task> taskPage = taskRepository.findAll(pageable);
        Page<TaskDTO> taskDTOPage = taskPage.map(task ->
                new TaskDTO(task.getUser(), task.getId(), task.getContent(),task.getDeadline(),task.getFinishedAt(),task.getStatus(),task.getCreatedAt(),task.getUpdatedAt())
        );
        return ResponseEntity.ok(taskDTOPage).getBody();
    }

    @Override
    public TaskDTO getTaskById(Long id) {
        logService.info(String.format("TaskService receive getTaskById id: %s", id));
        Task task = taskRepository.findById(id).get();
        logService.info(String.format("TaskService getTaskById id: %s success, return %s", id, task.toString()));
        return TaskConverter.toDto(task);
    }

    @Override
    public TaskDTO createTask(TaskDTO task) {
        if (null == task.getContent()) throw new BizException(TaskErrorException.TASK_CREATE_ERROR);

        logService.info(String.format("TaskService receive createTask task: %s", task.toString()));
        task.setCreatedAt(new Date());
        task.setUpdatedAt(new Date());
        task.setStatus(TaskStatus.NoStarted.getStatus());
        task.setUser(CurrentLocal.getThreadLocal().get().getId());
        if (null != task.getDeadline()) {
            if (task.getDeadline().before(new Date())) {
                task.setStatus(TaskStatus.Expired.getStatus());
            }
        }
        Task result = taskRepository.save(TaskConverter.toEntity(task));
        logService.info(String.format("TaskService createTask task: %s success, return %s", task.toString(), result.toString()));
        return TaskConverter.toDto(result);
    }

    @Override
    public TaskDTO updateTask(TaskDTO updatetask) {
        logService.info(String.format("TaskService receive updateTask task: %s", updatetask.toString()));
        TaskDTO old = new TaskDTO();
        Field[] fields = updatetask.getClass().getDeclaredFields();
        old = this.getTaskById(updatetask.getId());
        for (Field f : fields) {
            if ("content".equals(f.getName())) old.setContent(updatetask.getContent());
            if ("deadline".equals(f.getName())) old.setDeadline(updatetask.getDeadline());
            if ("status".equals(f.getName())) {
                old.setStatus(updatetask.getStatus());
                if (TaskStatus.Finished.getStatus().equals(updatetask.getStatus())) {
                    old.setFinishedAt(new Date());
                }
            }
        }
        old.setUpdatedAt(new Date());
        Task task = taskRepository.save(TaskConverter.toEntity(old));
        logService.info(String.format("TaskService updateTask task: %s success, return: %s ", updatetask.toString(), task.toString()));
        return TaskConverter.toDto(task);
    }
}
