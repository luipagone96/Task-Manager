package com.example.taskmanager.dto;

import com.example.taskmanager.model.Status;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskDTO {
    private Long id;
    private String title;
    private String description;
    private Status status;
    private Long assignedToId;
    private Long projectId;
}
