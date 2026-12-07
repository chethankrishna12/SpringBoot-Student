package com.jsp.SpringBoot_Student.util;

import lombok.Data;

@Data
public class ResponseStructure<T> {
	private int status;
	private T data;
	private String msg;
}