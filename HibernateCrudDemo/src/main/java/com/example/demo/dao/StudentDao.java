package com.example.demo.dao;

import java.util.List;

import com.example.demo.entity.Student;

// Defines the persistence contract used by the REST controller.
public interface StudentDao  {
	// Adds a new student entity to the database.
	public void save(Student theStudent);
	//no return
	
	// Finds a student by its primary key.
	public Student findById(Integer id);
	
	// Returns all student entities.
	public List<Student> findAll();
	
	// Finds all students matching a last name.
	public List<Student> findByLastName(String theLastName);
	
	// Updates the student record selected by primary key.
	public void updateStudentById(Integer id);
	
	// Deletes the student record selected by primary key.
	public void deleteStudentById(Integer id);
}
