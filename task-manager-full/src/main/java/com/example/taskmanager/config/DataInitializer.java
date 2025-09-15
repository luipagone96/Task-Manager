package com.example.taskmanager.config;

import com.example.taskmanager.model.Project;
import com.example.taskmanager.model.Status;
import com.example.taskmanager.model.Task;
import com.example.taskmanager.model.User;
import com.example.taskmanager.repository.ProjectRepository;
import com.example.taskmanager.repository.TaskRepository;
import com.example.taskmanager.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(UserRepository userRepository, ProjectRepository projectRepository, TaskRepository taskRepository) {
        return args -> {
            User alice = User.builder().name("Alice").email("alice@example.com").build();
            User bob = User.builder().name("Bob").email("bob@example.com").build();

            userRepository.save(alice);
            userRepository.save(bob);

            Project core = Project.builder().name("Core Platform").description("Platform core modules").build();
            Project website = Project.builder().name("Website").description("Public website").build();

            projectRepository.save(core);
            projectRepository.save(website);

            Task t1 = Task.builder().title("Design DB schema").description("Create initial ER model").status(Status.IN_PROGRESS).assignedTo(alice).project(core).build();
            Task t2 = Task.builder().title("Implement auth").description("JWT + Oauth later").status(Status.TODO).assignedTo(bob).project(core).build();
            Task t3 = Task.builder().title("Landing page revamp").description("Improve conversion").status(Status.REVIEW).assignedTo(alice).project(website).build();

            taskRepository.save(t1);
            taskRepository.save(t2);
            taskRepository.save(t3);
        };
    }
}
