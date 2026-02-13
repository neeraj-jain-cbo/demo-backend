package com.example.demo.dto;

import com.example.demo.domain.Status;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Schema(description = "Task Data Transfer Object")
public class TaskDto {

    @Schema(description = "Task ID", example = "1")
    private Long taskId;

    @Schema(description = "Task title", example = "Complete project")
    @NotBlank
    private String title;

    @Schema(description = "Task description", example = "Finish backend module")
    private String description;

    @Schema(description = "Task status", example = "OPEN")
    @NotNull
    private Status status;

    @Schema(description = "Due date in ISO format", example = "2026-03-01T12:00:00Z")
    @NotNull
    private OffsetDateTime dueDate;
}
