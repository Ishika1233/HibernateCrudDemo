package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dao.StudentDao;
import com.example.demo.entity.Student;

// Exposes the student REST API and translates HTTP requests into DAO operations.
@RestController
@RequestMapping("/api")
public class StudentController {
	
	// Provides persistence operations to this controller.
	private StudentDao theStudentDao;

	// Injects the student DAO implementation through constructor dependency injection.
	public  StudentController(StudentDao theStudentDao ) {
		this.theStudentDao = theStudentDao;
	}

	// Creates a student from the JSON request body.
	@PostMapping("/students")
	public String addStudent(@RequestBody Student s) {
		theStudentDao.save(s);
		return "student added succesfully";
	}

	// Retrieves one student using the ID in the URL.
	@GetMapping("/students/{id}")
	public Student getStudentById(@PathVariable Integer id) {
		Student s = theStudentDao.findById(id);
		return s;
	}
	
	// Retrieves every student stored in the database.
	@GetMapping("/students")
	public List<Student> getAll(){
		return theStudentDao.findAll();
	}

	// Retrieves students whose last name matches the URL value.
	@GetMapping("/students/lastName/{lastname}")
	public List<Student> getStudentByLastName(@PathVariable String lastname){
		return theStudentDao.findByLastName(lastname);
	}

	// Updates the student identified by the URL ID.
	@PutMapping("/students/{id}")
	public String updateStudentById(@PathVariable Integer id) {
		theStudentDao.updateStudentById(id);
		return "student updated suceessfully";
	}

	// Deletes the student identified by the URL ID.
	@DeleteMapping("/students/{id}")
	public String deleteStudentById(@PathVariable Integer id) {
		theStudentDao.deleteStudentById(id);
		return " deleted succesfully";
	}
	
	
	
	
	
}
