package com.example.studentcruddemo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.studentcruddemo.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Long> {

}
