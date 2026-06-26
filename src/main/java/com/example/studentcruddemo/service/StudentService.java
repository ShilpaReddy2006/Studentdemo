package com.example.studentcruddemo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.studentcruddemo.entity.Student;
import com.example.studentcruddemo.repository.StudentRepo;

@Service
public class StudentService {
	private final StudentRepo studentRepo;
	public StudentService(StudentRepo studentRepo) {
		this.studentRepo=studentRepo;
		
	}
	//create
	public Student create(Student student) {
		return studentRepo.save(student);
	}
	//getbyId
	public Student getStudent(Long id) {
		return studentRepo.findById(id)
				.orElseThrow(()->new RuntimeException("not found"));
		
	}
	public List<Student> getstudents(){
		return studentRepo.findAll();
	}
	public Student updatestudent(Long id,Student newstudent) {
		Student s=studentRepo.findById(id)
				.orElseThrow(()->new RuntimeException("notfound"));
		s.setName(newstudent.getName());
		s.setEmail(newstudent.getEmail());
		s.setAge(newstudent.getAge());
		return studentRepo.save(s);
	}
	public void deleteStudent(Long id) {
		if(!studentRepo.existsById(id)) {
			throw new RuntimeException("id not exists!");
		}
		studentRepo.deleteById(id);
	}
	

}
