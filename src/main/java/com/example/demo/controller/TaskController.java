package com.example.demo.controller;

import com.example.demo.domain.Status;
import com.example.demo.dto.TaskDto;
import com.example.demo.exception.NotFoundException;
import com.example.demo.mapper.TaskMapper;
import com.example.demo.service.TaskService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
@Tag(name = "Task API", description = "CRUD operations for Tasks")
public class TaskController {

    private final TaskService taskService;
    private final TaskMapper mapper;

    @Operation(summary = "Get all tasks (paginated)")
    @GetMapping
    public Page<TaskDto> all(Pageable pageable) {
        log.debug("all(): Request received");
        return taskService.getAllTasks(pageable);
    }

    @Operation(summary = "Get task by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task found"),
            @ApiResponse(responseCode = "404", description = "Task not found")
    })
    @GetMapping("/{id}")
    public TaskDto get(
            @Parameter(description = "Task ID") @PathVariable Long id) {
        log.debug("get(): Request received for TaskId: {}", id);
        return taskService.getTaskById(id);
    }

    @Operation(summary = "Create a new task")
    @ApiResponse(responseCode = "200", description = "Task created successfully")
    @PostMapping
    public TaskDto create(@Valid @RequestBody TaskDto dto) {
        log.debug("create(): Request received for TaskDto: {}", dto);
        return taskService.saveTask(dto);
    }

    @Operation(summary = "Update existing task")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task updated"),
            @ApiResponse(responseCode = "404", description = "Task not found")
    })
    @PutMapping("/{id}")
    public TaskDto update(
            @Parameter(description = "Task ID") @PathVariable Long id,
            @Valid @RequestBody TaskDto dto) {
        log.debug("update(): Request received for TaskId: {}", id);
        if (!taskService.isTaskExists(id)) {
            throw new NotFoundException("Task not found for TaskId: " + id);
        }
        dto.setTaskId(id);
        return taskService.saveTask(dto);
    }

    @Operation(summary = "Update task status")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Task status updated"),
            @ApiResponse(responseCode = "404", description = "Task not found")
    })
    @PatchMapping("/{id}/status")
    public TaskDto updateStatus(
            @Parameter(description = "Task ID") @PathVariable Long id,
            @Parameter(description = "New task status (e.g. TODO, OPEN, IN_PROGRESS, DONE)") @RequestParam Status status) {
        return taskService.updateStatus(id, status);
    }

    @Operation(summary = "Delete task by ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Task deleted"),
            @ApiResponse(responseCode = "404", description = "Task not found")
    })
    @DeleteMapping("/{id}")
    public void delete(
            @Parameter(description = "Task ID") @PathVariable Long id) {
        log.debug("delete(): Request received for TaskId: {}", id);
        if (!taskService.isTaskExists(id)) {
            log.warn("delete(): Task not found for TaskId: {}", id);
            throw new NotFoundException("Task not found for TaskId: " + id);
        }
        taskService.deleteTask(id);
    }
}
