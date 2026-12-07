package com.jsp.SpringBoot_Student.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity
@Data
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	@NotBlank(message = "Name Should Not be Blank")
	@Size(min = 3, max = 20)
	private String name;

	@NotNull(message = "Age Should Not be Blank")
	@Min(value = 18, message = "Minimum Age Should be 18")
	private int age;

	@NotBlank(message = "School Name Should Not be Blank")
	private String school;

	@NotBlank(message = "Email Should Not be Blank")
	@Email(message = "Email Should be in Proper Format")
	private String email;

	@Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&+=])(?=\\S+$).{8,20}$", message = "password should consist min 8 characters and max 20, at least one uppercase,number and special character should be there.")
	private String password;

	@Pattern(regexp = "^[6-9]\\d{9}$", message = "mobile number should be 10 digits")
	private String mobile;

	private String otp;


}
