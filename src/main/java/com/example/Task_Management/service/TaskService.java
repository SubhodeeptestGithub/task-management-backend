package com.example.Task_Management.service;


import com.example.Task_Management.model.Task;
import com.example.Task_Management.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    // 1. Create a new Task
    public Task createTask(Task task) {
        return taskRepository.save(task);
    }

    // 2. Get all tasks (with Optimization/Pagination for 500+ tasks)
    public Page<Task> getAllTasks(int page, int size) {
        return taskRepository.findAll(PageRequest.of(page, size));
    }

    // 3. Update a Task Status (Crucial for the React Drag-and-Drop Kanban Board)
    public Task updateTaskStatus(Long taskId, String newStatus) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + taskId));
        task.setStatus(newStatus);
        return taskRepository.save(task);
    }

    // 4. Delete a Task
    public void deleteTask(Long taskId) {
        taskRepository.deleteById(taskId);
    }
}