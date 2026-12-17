package com.example.demo.dao;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.Student;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import jakarta.transaction.Transactional;

// Implements student persistence using JPA EntityManager operations.
@Repository
public class StudentDaoImpl  implements StudentDao{
	
	// Manages JPA entities and database queries for this repository.
	private EntityManager  theEntityManager;
	
	// Receives the configured JPA EntityManager from Spring.
	@Autowired
	public StudentDaoImpl(EntityManager theEntityManager) {
	  this.theEntityManager = 	theEntityManager;
	}

	// Persists a new student inside a database transaction.
	@Override
	@Transactional
	public void save(Student theStudent) {
		theEntityManager.persist(theStudent);
		
	}

	// Loads one student entity by primary key.
	@Override
	public Student findById(Integer id) {
		Student s = theEntityManager.find(Student.class, id);
		return s;
	}

	// Executes a JPQL query that returns every student.
	@Override
	public List<Student> findAll() {
		TypedQuery<Student> query = theEntityManager.createQuery("FROM Student",Student.class);
		List<Student> students = query.getResultList();
		return students;
	}

	// Executes a parameterized JPQL query for matching last names.
	@Override
	public List<Student> findByLastName(String theLastName) {
		TypedQuery<Student> query = theEntityManager.createQuery("FROM Student where lastName =: theData",Student.class);
		query.setParameter("theData",theLastName);
		return query.getResultList();
	}

	// Finds and updates the target student's email inside a transaction.
	@Override
	@Transactional
	public void updateStudentById(Integer id) {
		Student s = theEntityManager.find(Student.class, id);
		if(s == null) {
			return ;
		}
		s.setEmail("work@gamil.com");
		theEntityManager.merge(s);	
	}

	// Finds and removes the target student inside a transaction.
	@Override
	@Transactional
	public void deleteStudentById(Integer id) {
		Student s =  theEntityManager.find(Student.class, id);
		theEntityManager.remove(s);
		
	}
	
	

}
