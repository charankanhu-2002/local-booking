package com.example.demo.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;

@Entity
@Table(name = "user")
@Data
@AllArgsConstructor
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.UUID)
	@Column(name = "id")
	String id;

	@Column(nullable = false)
	String fullname;

	@Column(nullable = false, unique = true)
	@Email
	String Email;

	@Column(nullable = false)
	String Password;
	@Column(unique = true)
	String PhoneNo;

	@Enumerated(EnumType.STRING)
	String Role;

	@CreationTimestamp
	private LocalDateTime createdAt;

}
