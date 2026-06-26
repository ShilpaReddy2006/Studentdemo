package com.example.studentcruddemo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.studentcruddemo.entity.Student;
import com.example.studentcruddemo.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	private final StudentService studentService;
	public StudentController(StudentService studentService) {
		this.studentService=studentService;
	}
	@PostMapping
	public Student create(@RequestBody Student student) {
		return studentService.create(student);
		
	}
	@GetMapping("/{id}")
	public Student getStudentById(@PathVariable Long id) {
		return studentService.getStudent(id);
	}
	@GetMapping
	public List<Student> getStudents(){
		return studentService.getstudents();
	}
	@PutMapping("/{id}")
	public Student update(@PathVariable Long id,@RequestBody Student newstudent) {
		return studentService.updatestudent(id, newstudent);
	}
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		studentService.deleteStudent(id);
		return "student deleted successfully!";
	}
	

}
