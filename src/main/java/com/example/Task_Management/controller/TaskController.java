package com.example.Task_Management.controller;

import com.example.Task_Management.model.Task;
import com.example.Task_Management.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*") // Allows your future React app to talk to this API
public class TaskController {

    @Autowired
    private TaskService taskService;

    // POST: http://localhost:8081/api/tasks (Create a task)
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Task task) {
        return ResponseEntity.ok(taskService.createTask(task));
    }

    // GET: http://localhost:8081/api/tasks?page=0&size=10 (Get paginated tasks)
    @GetMapping
    public ResponseEntity<Page<Task>> getAllTasks(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(taskService.getAllTasks(page, size));
    }

    // PUT: http://localhost:8081/api/tasks/1/status?status=IN_PROGRESS (Update status)
    @PutMapping("/{id}/status")
    public ResponseEntity<Task> updateTaskStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        return ResponseEntity.ok(taskService.updateTaskStatus(id, status));
    }

    // DELETE: http://localhost:8081/api/tasks/1 (Delete a task)
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.ok("Task deleted successfully!");
    }
}