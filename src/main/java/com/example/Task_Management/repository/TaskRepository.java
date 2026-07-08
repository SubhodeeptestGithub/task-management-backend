package com.example.Task_Management.repository;

import com.example.Task_Management.model.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    // Custom query with Pagination for optimization (handles 500+ tasks easily)
    Page<Task> findByUserId(Long userId, Pageable pageable);
}
