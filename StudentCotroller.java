package com.ebix.StudentsManagementSystem.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.ebix.StudentsManagementSystem.entity.Student;
import com.ebix.StudentsManagementSystem.service.StudentService;

@Controller
public class StudentCotroller {

	@Autowired
	private StudentService studentService;

	@GetMapping("/home")
	public String homePage() {
		return "home";
	}

	@GetMapping("/students")
	public String getAllStudents(Model model) {
		model.addAttribute("students", studentService.getAllStudents());
		return "students";
	}

	@GetMapping("/students/new")
	public String createStudentForm(Model model) {
		Student student = new Student();
		model.addAttribute("student", student);
		return "student_new";
	}

	@PostMapping("/students")
	public String saveStudent(@ModelAttribute("student") Student student) {
		studentService.saveStudent(student);
		return "redirect:/students";
	}

	@GetMapping("/students/edit/{id}")
	public String showEditForm(@PathVariable int id, Model model) {
		model.addAttribute("student", studentService.updateStudent(id));
		return "student-edit";
	}

	@PostMapping("students/edit/{id}")
	public String updateStudent(@PathVariable int id, @ModelAttribute("student") Student student) {
		Student existing = studentService.updateStudent(id);
		existing.setFirstname(student.getFirstname());
		existing.setLasttname(student.getLasttname());
		existing.setEmail(student.getEmail());
		studentService.saveStudent(existing);
		return "redirect:/students";
	}
    
	@GetMapping("students/{id}")
	public String deleteStudent(@PathVariable int id) {
		studentService.deleteById(id);
		return "redirect:/students";
	}
	
}
