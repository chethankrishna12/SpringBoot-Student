package com.jsp.SpringBoot_Student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.SpringBoot_Student.entity.Student;
import com.jsp.SpringBoot_Student.repository.StudentRepository;
import com.jsp.SpringBoot_Student.util.OtpUtil;

@Service
public class StudentService {

	@Autowired
	StudentRepository repo;
	
	@Autowired
	OtpUtil otputil;
	
	@Autowired
	EmailService emailService;

	public Student save(Student student) {
		String otp=otputil.generateOtp();
		student.setOtp(otp);
		Student s=repo.save(student);
		emailService.sendmail(s.getEmail(),s.getOtp());
		return s;
	}
	
	public String verifyStudent(int id, String otp) {
		Student s=fetchById(id);
		if(s.getOtp()!=null && otp.equals(s.getOtp())) {
			s.setOtp(null);
			repo.save(s);
			return "Email Verified Successfully";
		}
		return "Email Not Verified Successfully";
	}

	public List<Student> saveAll(List<Student> s) {
		return repo.saveAll(s);
	}

	public List<Student> fetchAll() {
		return repo.findAll();
	}

	public Student fetchById(int id) {
		Optional<Student> byId = repo.findById(id);
		if (byId.isPresent()) {
			return byId.get();
		}
		return null;
	}

	public Student findByName(String name) {
		return repo.findByname(name);
	}
	
	public List<Student> findByAge(int age){
		return repo.findByageGreaterThan(age);
	}

	
}
