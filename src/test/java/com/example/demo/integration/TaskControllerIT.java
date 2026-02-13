package com.example.demo.integration;

import com.example.demo.domain.Status;
import com.example.demo.dto.TaskDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.OffsetDateTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class TaskControllerIT {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    /* -------------------------
       GET /api/tasks
       ------------------------- */
    @Test
    void getAllTasks_returnsPagedResult() throws Exception {
        mockMvc.perform(get("/api/tasks")
                        .param("page", "0")
                        .param("size", "10"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content").isArray())
                .andExpect(jsonPath("$.pageable").exists());
    }

    /* -------------------------
       POST /api/tasks
       ------------------------- */
    @Test
    void createTask_returnsCreatedTask() throws Exception {
        TaskDto dto = new TaskDto();
        dto.setTitle("Integration Test Task");
        dto.setDescription("Test description");
        dto.setStatus(Status.OPEN);
        dto.setDueDate(OffsetDateTime.now().plusDays(7));

        mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.taskId").isNumber())
                .andExpect(jsonPath("$.title").value("Integration Test Task"))
                .andExpect(jsonPath("$.status").value("OPEN"));
    }

    /* -------------------------
       GET /api/tasks/{id}
       ------------------------- */
    @Test
    void getTaskById_returnsTask() throws Exception {
        Long taskId = createTaskAndReturnId();

        mockMvc.perform(get("/api/tasks/{id}", taskId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.taskId").value(taskId))
                .andExpect(jsonPath("$.title").exists());
    }

    @Test
    void getTaskById_notFound() throws Exception {
        mockMvc.perform(get("/api/tasks/{id}", 9999))
                .andExpect(status().isNotFound());
    }

    /* -------------------------
       PUT /api/tasks/{id}
       ------------------------- */
    @Test
    void updateTask_updatesAndReturnsTask() throws Exception {
        Long taskId = createTaskAndReturnId();

        TaskDto updated = new TaskDto();
        updated.setTitle("Updated title");
        updated.setDescription("Updated description");
        updated.setStatus(Status.DONE);
        updated.setDueDate(OffsetDateTime.now().plusDays(7));

        mockMvc.perform(put("/api/tasks/{id}", taskId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.taskId").value(taskId))
                .andExpect(jsonPath("$.title").value("Updated title"))
                .andExpect(jsonPath("$.status").value("DONE"));
    }

    @Test
    void updateTask_notFound() throws Exception {
        TaskDto dto = new TaskDto();
        dto.setTitle("Does not exist");
        dto.setStatus(Status.OPEN);
        dto.setDueDate(OffsetDateTime.now().plusDays(7));

        mockMvc.perform(put("/api/tasks/{id}", 9999)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isNotFound());
    }

    /* -------------------------
       DELETE /api/tasks/{id}
       ------------------------- */
    @Test
    void deleteTask_deletesSuccessfully() throws Exception {
        Long taskId = createTaskAndReturnId();

        mockMvc.perform(delete("/api/tasks/{id}", taskId))
                .andExpect(status().isOk());

        mockMvc.perform(get("/api/tasks/{id}", taskId))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteTask_notFound() throws Exception {
        mockMvc.perform(delete("/api/tasks/{id}", 9999))
                .andExpect(status().isNotFound());
    }

    /* -------------------------
       Helper
       ------------------------- */
    private Long createTaskAndReturnId() throws Exception {
        TaskDto dto = new TaskDto();
        dto.setTitle("Helper task");
        dto.setDescription("Helper description");
        dto.setStatus(Status.OPEN);
        dto.setDueDate(OffsetDateTime.now().plusDays(7));

        String response = mockMvc.perform(post("/api/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        return objectMapper.readValue(response, TaskDto.class).getTaskId();
    }
}
