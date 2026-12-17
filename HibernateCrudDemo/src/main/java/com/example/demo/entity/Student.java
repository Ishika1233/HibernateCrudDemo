package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// Maps each Student Java object to a row in the student database table.
@Entity
@Table(name="student")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
	// Identifies the entity uniquely and generates IDs automatically.
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY) 
	@Column(name="id")
	private Integer id;
	
	// Stores the student's first name.
	@Column(name="first_name")
	private String firstName;
	
	// Stores the student's last name.
	@Column(name="last_name")
	private String lastName;
	
	// Stores the student's email address.
	@Column(name="email")
	private String email;
}
