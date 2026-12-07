package com.jsp.SpringBoot_Student.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.SpringBoot_Student.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {
	Student findByname(String name);
	
	List<Student> findByageGreaterThan(int age);
}
