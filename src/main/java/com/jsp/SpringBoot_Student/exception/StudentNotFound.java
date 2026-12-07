package com.jsp.SpringBoot_Student.exception;

public class StudentNotFound extends RuntimeException{
	public String getMessage() {
		return "Student Not Found";
	}
}
