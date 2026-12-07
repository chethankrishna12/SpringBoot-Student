package com.jsp.SpringBoot_Student.exception;

import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(StudentNotFound.class)
	public String SNF(StudentNotFound s) {
		return s.getMessage();
	}
}
