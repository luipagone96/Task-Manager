package com.example.taskmanager.service;

import com.example.taskmanager.dto.ProjectDTO;
import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.model.Project;
import com.example.taskmanager.repository.ProjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    public ProjectDTO create(ProjectDTO dto) {
        Project p = Project.builder().name(dto.getName()).description(dto.getDescription()).build();
        Project saved = projectRepository.save(p);
        return map(saved);
    }

    public ProjectDTO getById(Long id) {
        return projectRepository.findById(id).map(this::map).orElseThrow(() -> new ResourceNotFoundException("Project not found: " + id));
    }

    public List<ProjectDTO> getAll() {
        return projectRepository.findAll().stream().map(this::map).collect(Collectors.toList());
    }

    private ProjectDTO map(Project p) {
        return ProjectDTO.builder().id(p.getId()).name(p.getName()).description(p.getDescription()).build();
    }
}
