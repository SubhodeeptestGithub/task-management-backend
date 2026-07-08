package com.example.Task_Management.model;
import jakarta.persistence.*;
import lombok.Data;
import java.time.*;

@Entity 
@Table(name="users")
@Data
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column(nullable=false ,unique=true)
	private String username;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(name = "password_hash", nullable = false)
    private String passwordHash;

    private String role = "ROLE_USER";

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
}
