package com.example.taskmanager.service;

import com.example.taskmanager.dto.TaskDTO;
import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.model.Project;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import com.example.taskmanager.model.Status;
import com.example.taskmanager.repository.ProjectRepository;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;

    public List<TaskDTO> getAll() {
        return taskRepository.findAll().stream().map(this::map).collect(Collectors.toList());
    }

    public TaskDTO getById(Long id) {
        return taskRepository.findById(id).map(this::map).orElseThrow(() -> new ResourceNotFoundException("Task not found: " + id));
    }

    @Transactional
    public TaskDTO create(TaskDTO dto) {
        Task t = Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(dto.getStatus() == null ? Status.TODO : dto.getStatus())
                .build();

        if (dto.getAssignedToId() != null) {
            User u = userRepository.findById(dto.getAssignedToId()).orElseThrow(() -> new ResourceNotFoundException("User not found: " + dto.getAssignedToId()));
            t.setAssignedTo(u);
        }

        if (dto.getProjectId() != null) {
            Project p = projectRepository.findById(dto.getProjectId()).orElseThrow(() -> new ResourceNotFoundException("Project not found: " + dto.getProjectId()));
            t.setProject(p);
        }

        Task saved = taskRepository.save(t);
        return map(saved);
    }

    @Transactional
    public TaskDTO update(Long id, TaskDTO dto) {
        Task existing = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found: " + id));
        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setStatus(dto.getStatus() == null ? existing.getStatus() : dto.getStatus());

        if (dto.getAssignedToId() != null) {
            User u = userRepository.findById(dto.getAssignedToId()).orElseThrow(() -> new ResourceNotFoundException("User not found: " + dto.getAssignedToId()));
            existing.setAssignedTo(u);
        } else {
            existing.setAssignedTo(null);
        }

        if (dto.getProjectId() != null) {
            Project p = projectRepository.findById(dto.getProjectId()).orElseThrow(() -> new ResourceNotFoundException("Project not found: " + dto.getProjectId()));
            existing.setProject(p);
        } else {
            existing.setProject(null);
        }

        Task saved = taskRepository.save(existing);
        return map(saved);
    }

    public void delete(Long id) {
        Task t = taskRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Task not found: " + id));
        taskRepository.delete(t);
    }

    public List<TaskDTO> findByStatus(Status status) {
        return taskRepository.findByStatus(status).stream().map(this::map).collect(Collectors.toList());
    }

    public List<TaskDTO> findByAssignee(Long userId) {
        return taskRepository.findByAssignedToId(userId).stream().map(this::map).collect(Collectors.toList());
    }

    private TaskDTO map(Task t) {
        return TaskDTO.builder()
                .id(t.getId())
                .title(t.getTitle())
                .description(t.getDescription())
                .status(t.getStatus())
                .assignedToId(t.getAssignedTo() != null ? t.getAssignedTo().getId() : null)
                .projectId(t.getProject() != null ? t.getProject().getId() : null)
                .build();
    }
}
