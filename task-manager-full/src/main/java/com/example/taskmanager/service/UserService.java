package com.example.taskmanager.service;

import com.example.taskmanager.dto.UserDTO;
import com.example.taskmanager.exception.ResourceNotFoundException;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserDTO createUser(UserDTO dto) {
        User u = User.builder().name(dto.getName()).email(dto.getEmail()).build();
        User saved = userRepository.save(u);
        return map(saved);
    }

    public UserDTO getById(Long id) {
        return userRepository.findById(id).map(this::map).orElseThrow(() -> new ResourceNotFoundException("User not found: " + id));
    }

    public List<UserDTO> getAll() {
        return userRepository.findAll().stream().map(this::map).collect(Collectors.toList());
    }

    private UserDTO map(User u) {
        return UserDTO.builder().id(u.getId()).name(u.getName()).email(u.getEmail()).build();
    }
}
