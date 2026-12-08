package com.jsp.SpringBoot_Student.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.SpringBoot_Student.entity.Student;
import com.jsp.SpringBoot_Student.repository.StudentRepository;
import com.jsp.SpringBoot_Student.service.EmailService;
import com.jsp.SpringBoot_Student.service.StudentService;
import com.jsp.SpringBoot_Student.util.OtpUtil;
import com.jsp.SpringBoot_Student.util.ResponseStructure;

import jakarta.validation.Valid;

@RestController
public class StudentController {
	
	@Autowired
	StudentService service; 
	
	@Autowired
	EmailService emailservice;
	


	@PostMapping("/save")
	public ResponseEntity<ResponseStructure<Student>> saveStudent(@Valid @RequestBody Student s) {
		Student student= service.save(s);
		ResponseStructure<Student> rs=new ResponseStructure<>();
		rs.setStatus(HttpStatus.CREATED.value());
		rs.setData(student);
		rs.setMsg("Data Inserted");
		return new ResponseEntity<>(rs,HttpStatus.CREATED);
	}
	
	@GetMapping("/verify/{id}/{otp}")
	public String verify(@PathVariable int id,@PathVariable String otp) {
		return service.verifyStudent(id,otp);
	}
	
	
	@PostMapping("/saveall")
	public List<Student> saveAllStudent(@RequestBody List<@Valid Student> student) {
		return service.saveAll(student);
	}
	
	@GetMapping("/findAll")
	public List<Student> findAll() {
		return service.fetchAll();
	}
	
	@GetMapping("find/{id}")
	public Student findByid(@PathVariable int id) {
		return service.fetchById(id);
	}
	

	@GetMapping("/findname/{name}")
	public Student findByName(@PathVariable String name){
		return service.findByName(name);
	}
	
	@GetMapping("/findage/{age}")
	public List<Student> findBynameAndAge(@PathVariable int age){ 
		return service.findByAge(age);
	}
	
	
	@GetMapping("/email")
	public String verifyMail(@RequestParam String toEmail,@RequestParam String otp) {
		 return emailservice.sendmail(toEmail, otp);
	}
	
	

}
