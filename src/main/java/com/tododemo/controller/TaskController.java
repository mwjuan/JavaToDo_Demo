package com.tododemo.controller;

import com.tododemo.dto.TaskDTO;
import com.tododemo.entity.Task;
import com.tododemo.service.LogService;
import com.tododemo.service.TaskService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Api(tags = "任务")
@RestController
@Slf4j
public class TaskController {
    @Autowired
    TaskService taskService;
    @Autowired
    LogService logService;

    @ApiOperation(value = "普通用户获取任务列表")
    @GetMapping("/user/{userId}/tasks")
    private Page<TaskDTO> getUserTasks(@Validated TaskDTO taskDTO) {
        logService.info(String.format("Receive request: GET user tasks, param %s", taskDTO.toString()));
        Page<TaskDTO> tasksDTO = taskService.getAllTasks(taskDTO);
        logService.info(String.format("Send response: GET param %s, return: %s", taskDTO.toString(), tasksDTO.toString()));
        return tasksDTO;
    }

    @ApiOperation(value = "新建任务")
    @PostMapping("/user/{userId}/tasks")
    private TaskDTO createTask(@PathVariable("userId") Long userId, @RequestBody TaskDTO taskDTO) {
        logService.info(String.format("Receive request: POST /user/%s/tasks, body: %s", userId, taskDTO.toString()));
        TaskDTO result = taskService.createTask(taskDTO);
        logService.info(String.format("Send response: POST /user/%s/tasks, return: %s", userId, result.toString()));
        return result;
    }

    @ApiOperation(value = "更新任务")
    @PutMapping("/user/{userId}/tasks")
    private TaskDTO updateTask(@PathVariable("userId") Long userId, @RequestBody TaskDTO taskDTO) {
        logService.info(String.format("Receive request: PUT /user/%s/tasks, body: %s", userId, taskDTO.toString()));
        TaskDTO result = taskService.updateTask(taskDTO);
        logService.info(String.format("Send response: PUT /user/%s/tasks, return: %s", userId, result.toString()));
        return result;
    }

    @ApiOperation(value = "删除任务")
    @DeleteMapping("/user/{userId}/tasks/{taskId}")
    private void deleteTask(@PathVariable("userId") Long userId, @PathVariable("taskId") Long taskId) {
        logService.info(String.format("Receive request: DELETE /user/%s/tasks/%s", userId, taskId));
        taskService.deleteTask(taskId);
    }

    @ApiOperation(value = "获取任务详情")
    @GetMapping("/user/{userId}/tasks/{taskId}")
    private TaskDTO getTask(@PathVariable("userId") Long userId, @PathVariable("taskId") Long taskId) {
        logService.info(String.format("Receive request: GET /user/%s/tasks/%s", userId, taskId));
        TaskDTO taskDTO = taskService.getTaskById(taskId);
        logService.info(String.format("Send response: GET /user/%s/tasks/%s, body: %", userId, taskId, taskDTO.toString()));
        return taskDTO;
    }

    @ApiOperation(value = "管理员获取任务列表")
    @GetMapping("/admin/tasks")
    private Page<TaskDTO> getTasks(@Validated TaskDTO taskDTO) {
        logService.info(String.format("Receive request: GET /admin/tasks, param: %s", taskDTO.toString()));
        Page<TaskDTO> tasksDTO = taskService.getAllTasks(taskDTO);
        logService.info(String.format("Send response: GET /admin/tasks, param: %s, body: %s", taskDTO.toString(), tasksDTO.toString()));
        return tasksDTO;
    }

    @ApiOperation(value = "管理员更新任务")
    @PutMapping("/admin/tasks")
    private TaskDTO adminUpdateTask(@RequestBody TaskDTO taskDTO) {
        logService.info(String.format("Receive request: PUT /admin/tasks, body: %s", taskDTO.toString()));
        TaskDTO result = taskService.updateTask(taskDTO);
        logService.info(String.format("Send response: PUT /admin/tasks, body: %s, return: %s", taskDTO.toString(), result.toString()));
        return result;
    }

    @ApiOperation(value = "管理员获取任务详情")
    @GetMapping("/admin/tasks/{taskId}")
    private TaskDTO adminGetTask(@PathVariable("taskId") Long taskId) {
        logService.info(String.format("Receive request: GET /admin/tasks/%", taskId));
        TaskDTO taskDTO = taskService.getTaskById(taskId);
        logService.info(String.format("Send response: GET /admin/tasks/%, body: %s", taskId, taskDTO.toString()));
        return taskDTO;
    }

    @ApiOperation(value = "管理员删除任务")
    @DeleteMapping("/admin/tasks/{taskId}")
    private void adminDeleteTask(@PathVariable Long taskId) {
        logService.info(String.format("Receive request: DELETE /admin/tasks/%", taskId));
        taskService.deleteTask(taskId);
    }
}
