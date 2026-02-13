package com.example.demo.service;

import com.example.demo.domain.Status;
import com.example.demo.dto.TaskDto;
import com.example.demo.exception.NotFoundException;
import com.example.demo.mapper.TaskMapper;
import com.example.demo.repository.TaskRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository repository;
    private final TaskMapper mapper;

    public Page<TaskDto> getAllTasks(Pageable pageable) {
        log.info("getAllTasks(): Getting all tasks");
        return repository.findAll(pageable).map(mapper::toDto);
    }

    public TaskDto getTaskById(Long id) {
        log.info("getTaskById(): Getting Task for taskId: {}", id);
        return mapper.toDto(
                repository.findById(id)
                        .orElseThrow(() -> {
                            log.warn("getTaskById(): Task not found for taskId: {}", id);
                            return new NotFoundException("Task not found for TaskId: " + id);
                        }));
    }

    public boolean isTaskExists(Long id) {
        log.debug("isTaskExists(): Checking if Task exists for taskId: {}", id);
        return repository.existsById(id);
    }

    @Transactional
    public TaskDto saveTask(TaskDto dto) {
        log.info("saveTask(): Saving Task for TaskDto: {}", dto);
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    @Transactional
    public TaskDto updateStatus(Long id, Status status) {
        log.info("updateStatus(): Updating Task for taskId: {} and status: {}", id, status);
        TaskDto dto = getTaskById(id);
        log.info("updateStatus(): Existing Task: {}", dto);
        dto.setStatus(status);
        log.info("updateStatus(): Updating Task status as per taskDto: {}", dto);
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    @Transactional
    public void deleteTask(Long id) {
        log.info("deleteTask(): Deleting Task for taskId: {}", id);
        repository.deleteById(id);
    }
}
