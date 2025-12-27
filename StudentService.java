package com.ebix.StudentsManagementSystem.service;

import java.util.List;

import com.ebix.StudentsManagementSystem.entity.Student;

public interface StudentService {

	public List<Student> getAllStudents();
	public Student saveStudent(Student student);
	public Student updateStudent(int id);
	public void deleteById(int id);
}
